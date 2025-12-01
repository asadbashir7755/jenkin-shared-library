def call(){
  echo "starting backend test"
  dir('backend'){
  sh '''
  npm ci
  npm run test:unit
  npm run test:integration
  '''
  echo "backend test end"
  }
}
