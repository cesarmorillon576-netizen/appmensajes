<?php

use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;
use App\Http\Controllers\MessageController;
use App\Http\Controllers\UserController;

// ruta para obtener los mensajes
Route::get('/message', [MessageController::class, 'index']);

// ruta para enviar mensaje
Route::post('/message', [MessageController::class, 'store']);

// ruta para iniciar sesion
Route::post('/login', [UserController::class, 'login']);

// registrar usuariosssss
Route::post('/register', [UserController::class, 'store']);

/*
    por si se me olvida

    {
    "email":"persona@gmail.com",
    "password":"12345678"
    }
 */ 