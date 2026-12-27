const fs = require('node:fs/promises');
const path = require('node:path');

const API_URL = process.env.OPENAPI_URL
  || 'http://localhost:8080/api/v1/v3/api-docs';

const OUTPUT_DIR = path.join(__dirname, 'src');
const OUTPUT_FILE = path.join(OUTPUT_DIR, 'openapi.json');

async function downloadOpenApi() {
  console.log('Downloading OpenAPI specification...');

  const response = await fetch(API_URL);

  if (!response.ok) {
    throw new Error(
      `OpenAPI download failed: HTTP ${response.status}`
    );
  }

  const specification = await response.json();

  if (!specification.openapi || !specification.paths) {
    throw new Error('Invalid OpenAPI specification');
  }

  await fs.mkdir(OUTPUT_DIR, { recursive: true });

  await fs.writeFile(
    OUTPUT_FILE,
    JSON.stringify(specification, null, 2),
    'utf8'
  );

  console.log('OpenAPI specification downloaded successfully.');
}

downloadOpenApi().catch(error => {
  console.error(error.message);
  process.exitCode = 1;
});
