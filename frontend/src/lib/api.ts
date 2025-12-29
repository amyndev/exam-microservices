import axios from 'axios';

export const api = axios.create({
    baseURL: 'http://localhost:9999',
});

api.interceptors.request.use((config) => {
    const token = localStorage.getItem('access_token');
    if (token) {
        config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
});

export const login = async (username, password) => {
    // Keycloak Password Grant Flow
    const params = new URLSearchParams();
    params.append('grant_type', 'password');
    params.append('client_id', 'wallet-client');
    params.append('username', username);
    params.append('password', password);

    // Note: In real app, client_secret might be needed if client is confidential, 
    // but for 'wallet-client' we enabled Direct Access Grants and it's public (Standard Flow).

    const response = await axios.post('http://localhost:8080/realms/wallet-realm/protocol/openid-connect/token', params);
    return response.data;
};
