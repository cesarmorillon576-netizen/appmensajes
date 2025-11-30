<?php

namespace App\Http\Controllers;

use App\Http\Controllers\Controller;
use Illuminate\Http\Request;
use App\Models\Message;

class MessageController extends Controller
{

    // todos los mensajesss
    public function index(){
        $mensajes = Message::with('user')->get();
        return response()->json($mensajes, 200);
    }

    // "enviar" mensaje
    public function store(Request $request){
        $request ->validate([
            'user_id' => 'required',
            'text' => 'required'
        ]);

        return Message::create([
            'user_id' => $request->user_id,
            'text' => $request->text
        ]);
    }
}
