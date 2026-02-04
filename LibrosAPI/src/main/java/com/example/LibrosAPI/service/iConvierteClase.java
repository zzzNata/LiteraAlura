package com.example.LibrosAPI.service;

    public interface iConvierteClase {
        public default <T> T obtenerDatos(String json, Class<T> clase) {
            return null;
        }
    }
