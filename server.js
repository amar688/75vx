const http = require('http'), fs = require('fs'), path = require('path');
const PORT = process.env.PORT || process.env.SERVER_PORT || 3000;
http.createServer((req, res) => {
  const send = (code, body) => { res.writeHead(code, { 'Content-Type': 'application/json; charset=utf-8' }); res.end(body); };
  const url = req.url.split('?')[0];
  if (url.startsWith('/lcapi/')) return send(501, '{"error":"هذي الخدمة لسه ما تشتغل"}');
  const file = path.normalize(url).replace(/^[/\\]+/, '').replace(/\\/g, '/');
  if (req.method !== 'GET' || !/^(lonacord|static)\/[\w./-]+$/.test(file) || file.includes('..')) return send(404, '{"error":"not found"}');
  fs.readFile(path.join(__dirname, file), (err, data) => err ? send(404, '{"error":"not found"}') : send(200, data));
}).listen(PORT, () => console.log('Noel server on port ' + PORT));
