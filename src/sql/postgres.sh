#!/bin/sh

# docker pull postgres:18

# docker volume create lab1-data

docker run --name postgres-db \
  -e POSTGRES_PASSWORD=laboratorio1 \
  -e POSTGRES_USER=pablo \
  -e POSTGRES_DB=bugtracker \
  -p 5432:5432 \
  -v lab1-data:/var/lib/postgresql/data \
  -d postgres