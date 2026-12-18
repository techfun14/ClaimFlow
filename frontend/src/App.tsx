import { useState } from 'react'
import type { FormEvent } from 'react'
import './App.css'

type User = {
  userId: number
  fullName: string
  email: string
  companyId: number
  companyCode: string
  branchId: number
  role: string
}

type Claim = {
  id: number
  claimNumber: string
  memberName: string
  insurerName: string | null
  claimAmount: number
  status: string
  submittedAt: string | null
  createdAt: string | null
}

const API_BASE = import.meta.env.VITE_API_BASE_URL ?? '/api'

function App() {
  const [companyCode, setCompanyCode] = useState('')
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')
  const [credentials, setCredentials] = useState<string | null>(null)
  const [user, setUser] = useState<User | null>(null)
  const [claims, setClaims] = useState<Claim[]>([])
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')

  async function loadWorkspace(auth: string) {
    const headers = { Authorization: `Basic ${auth}`, Accept: 'application/json' }
    const [userResponse, claimsResponse] = await Promise.all([
      fetch(`${API_BASE}/auth/me`, { headers }),
      fetch(`${API_BASE}/claims`, { headers }),
    ])
    if (userResponse.status === 401 || claimsResponse.status === 401) {
      throw new Error('The company code, email or password is incorrect.')
    }
    if (!userResponse.ok || !claimsResponse.ok) {
      throw new Error('ClaimFlow could not load your workspace. Please try again.')
    }
    const [userData, claimData] = await Promise.all([userResponse.json(), claimsResponse.json()])
    setUser(userData)
    setClaims(claimData)
  }

  async function handleLogin(event: FormEvent<HTMLFormElement>) {
    event.preventDefault()
    setError('')
    setLoading(true)
    const encoded = btoa(`${companyCode.trim()}|${email.trim()}:${password}`)
    try {
      await loadWorkspace(encoded)
      setCredentials(encoded)
      setPassword('')
    } catch (cause) {
      setError(cause instanceof Error ? cause.message : 'Sign in failed.')
    } finally {
      setLoading(false)
    }
  }

  function handleLogout() {
    setCredentials(null)
    setUser(null)
    setClaims([])
    setPassword('')
    setError('')
  }

  if (user && credentials) {
    return (
      <div className="app-shell">
        <aside className="sidebar">
          <div className="brand"><span className="brand-mark">CF</span><span>ClaimFlow</span></div>
          <div className="workspace-label">WORKSPACE</div>
          <div className="nav-item active"><span>▦</span> Claims</div>
          <div className="sidebar-bottom">
            <div className="avatar">{user.fullName.slice(0, 1).toUpperCase()}</div>
            <div className="user-mini"><strong>{user.fullName}</strong><span>{user.role}</span></div>
            <button className="logout-icon" onClick={handleLogout} aria-label="Sign out" title="Sign out">↪</button>
          </div>
        </aside>
        <main className="main-content">
          <header className="topbar">
            <div><span className="breadcrumb-muted">Workspace</span><span className="breadcrumb-separator">/</span><strong>Claims</strong></div>
            <div className="topbar-company"><span className="status-dot" />{user.companyCode}</div>
          </header>
          <section className="page-content">
            <div className="page-heading">
              <div><div className="eyebrow">CLAIMS MANAGEMENT</div><h1>Claims</h1><p>View and track claims submitted by your organisation.</p></div>
              <div className="company-pill"><span className="company-avatar">{user.companyCode.slice(0, 1)}</span><span><strong>{user.companyCode}</strong><small>Company workspace</small></span></div>
            </div>
            <div className="metric-grid">
              <article className="metric-card"><span className="metric-icon blue">▤</span><span className="metric-label">Total claims</span><strong>{claims.length}</strong><small>Across this company</small></article>
              <article className="metric-card"><span className="metric-icon amber">◷</span><span className="metric-label">Pending claims</span><strong>{claims.filter(claim => !['SETTLED', 'CLOSED', 'DENIED'].includes(claim.status.toUpperCase())).length}</strong><small>Awaiting action</small></article>
              <article className="metric-card"><span className="metric-icon green">✓</span><span className="metric-label">Closed claims</span><strong>{claims.filter(claim => ['SETTLED', 'CLOSED'].includes(claim.status.toUpperCase())).length}</strong><small>Completed processing</small></article>
            </div>
            <section className="claims-panel">
              <div className="panel-heading"><div><h2>All claims</h2><p>Your organisation's claim register</p></div><span className="count-pill">{claims.length} records</span></div>
              {loading ? <div className="empty-state"><div className="spinner"/><strong>Loading workspace…</strong></div> : claims.length === 0 ? (
                <div className="empty-state"><div className="empty-icon"><span>▤</span></div><h3>No claims yet</h3><p>There are no claims available for <strong>{user.companyCode}</strong>.<br/>New claims will appear here when they are registered.</p></div>
              ) : (
                <div className="table-wrap"><table><thead><tr><th>Claim number</th><th>Member</th><th>Insurer</th><th>Amount</th><th>Status</th></tr></thead><tbody>{claims.map(claim => <tr key={claim.id}><td className="claim-number">{claim.claimNumber}</td><td>{claim.memberName}</td><td>{claim.insurerName || '—'}</td><td>{Number(claim.claimAmount).toLocaleString('en-IN', { style: 'currency', currency: 'INR' })}</td><td><span className="claim-status">{claim.status.replaceAll('_', ' ')}</span></td></tr>)}</tbody></table></div>
              )}
            </section>
            <footer className="page-footer">ClaimFlow · Claims Core <span>Secure company workspace</span></footer>
          </section>
        </main>
      </div>
    )
  }

  return (
    <main className="login-page">
      <div className="login-decoration decoration-one"/><div className="login-decoration decoration-two"/>
      <section className="login-card">
        <div className="login-brand"><span className="brand-mark">CF</span><span>ClaimFlow</span></div>
        <div className="login-intro"><div className="eyebrow">CLAIMS MANAGEMENT PLATFORM</div><h1>Welcome back</h1><p>Sign in to access your organisation's claims workspace.</p></div>
        <form onSubmit={handleLogin} className="login-form">
          <label htmlFor="companyCode">Company code</label><input id="companyCode" autoComplete="organization" placeholder="e.g. AM001" value={companyCode} onChange={event => setCompanyCode(event.target.value)} required />
          <label htmlFor="email">Work email</label><input id="email" type="email" autoComplete="username" placeholder="name@company.com" value={email} onChange={event => setEmail(event.target.value)} required />
          <div className="password-label"><label htmlFor="password">Password</label></div><input id="password" type="password" autoComplete="current-password" placeholder="Enter your password" value={password} onChange={event => setPassword(event.target.value)} required />
          {error && <div className="error-message" role="alert">{error}</div>}
          <button className="sign-in-button" type="submit" disabled={loading}>{loading ? 'Signing in…' : 'Sign in'} <span>→</span></button>
        </form>
        <div className="login-security"><span>▣</span> Your workspace is protected by secure authentication.</div>
      </section>
      <div className="login-footer">© {new Date().getFullYear()} ClaimFlow <span>Claims Core · Phase 1</span></div>
    </main>
  )
}

export default App
