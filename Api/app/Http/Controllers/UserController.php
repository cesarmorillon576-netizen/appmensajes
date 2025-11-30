<?php

namespace App\Http\Controllers;

use App\Http\Controllers\Controller;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Hash;
use App\Models\User;
class UserController extends Controller
{
    public function login(Request $request){
        $request ->validate(['email' => 'required|email', 'password' => 'required']);

        $user = User::where('email', $request->email)->first();

        if(!Hash::check($request->password, $user->password)){
            return response()->json([], 401);
        }

        return response()->json($user, 200);
    }

    public function store(Request $request){
        $request ->validate(['nombre' => 'required', 'email' => 'required|email', 'password' => 'required']);
        $datos = $request->all();
        $datos['password'] = Hash::make($request->password);

        $user = User::create($datos);

        return response()->json([$user], 200);
    }
}
