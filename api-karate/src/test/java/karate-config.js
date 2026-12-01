function fn() {
  // Ambiente: mvn test -Dkarate.env=staging  (por defecto: demo)
  var env = karate.env || 'demo';
  karate.log('karate.env =', env);

  var config = {
    env: env,
    baseUrl: 'https://restful-booker.herokuapp.com',
    // Credenciales públicas de la app de práctica. En un proyecto real se pasan
    // como propiedades/secretos del pipeline: -Dbooker.user=... -Dbooker.password=...
    adminUser: karate.properties['booker.user'] || 'admin',
    adminPassword: karate.properties['booker.password'] || 'password123'
  };

  if (env == 'local') {
    config.baseUrl = 'http://localhost:3001';
  }

  karate.configure('connectTimeout', 15000);
  karate.configure('readTimeout', 30000);
  karate.configure('retry', { count: 3, interval: 2000 });
  karate.configure('headers', { Accept: 'application/json' });
  return config;
}
