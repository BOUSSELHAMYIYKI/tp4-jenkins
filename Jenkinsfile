pipeline {
  agent any
  stages {
    stage('Build & Test') {
      steps {
        sh 'mvn -B test'
      }
    }
  }
}
