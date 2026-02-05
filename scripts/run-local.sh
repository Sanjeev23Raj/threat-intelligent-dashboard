#!/bin/bash
# Helper to run services locally
cd backend
./mvnw clean install
java -jar ingestion-service/target/*.jar &
cd ../frontend/dashboard-ui
npm run dev
