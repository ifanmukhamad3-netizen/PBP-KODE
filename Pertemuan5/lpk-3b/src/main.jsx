import { createRoot } from 'react-dom/client'
import App from './App.jsx'

// Catatan: StrictMode dari template Vite dilepas karena mode dev-nya menjalankan
// efek dua kali saat mount sehingga pasangan useEffect load–save localStorage
// pada App.jsx saling menimpa (data terlihat hilang setelah refresh).
createRoot(document.getElementById('root')).render(
  <App />,
)
