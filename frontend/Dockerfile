# Estágio 1: Build do Angular
FROM node:20-alpine AS build
WORKDIR /app
COPY package*.json ./
RUN npm install
COPY . .
RUN npm run build --configuration=production

# Estágio 2: Nginx
FROM nginx:alpine
# ATENÇÃO: Verifique se a pasta gerada dentro de /dist tem esse nome mesmo (pode ser /dist/simulador/browser ou algo similar)
COPY --from=build /app/dist/frontend/browser /usr/share/nginx/html
COPY nginx.conf /etc/nginx/conf.d/default.conf
EXPOSE 80