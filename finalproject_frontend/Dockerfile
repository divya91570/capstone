# # ---------- Stage 1: Build ----------
# FROM node:20-alpine AS build
# WORKDIR /app

# COPY package*.json ./
# RUN npm install

# COPY . .
# RUN npx ng build finalproject_frontend --configuration production


# # ---------- Stage 2: Nginx ----------
# FROM nginx:alpine

# RUN rm -rf /usr/share/nginx/html/*

# COPY --from=build /app/dist/finalproject_frontend /usr/share/nginx/html

# EXPOSE 80

# CMD ["nginx", "-g", "daemon off;"]


# Build stage
# Build stage
FROM node:20-alpine AS build
WORKDIR /app

COPY package*.json ./
RUN npm install

COPY . .
RUN npx ng build finalproject_frontend --configuration production

# Runtime stage
FROM nginx:alpine
COPY --from=build /app/dist/finalproject_frontend/browser/ /usr/share/nginx/html
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]

