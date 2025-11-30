<?php

namespace Database\Seeders;

use Illuminate\Database\Console\Seeds\WithoutModelEvents;
use Illuminate\Database\Seeder;
use Illuminate\Support\Facades\Hash;
use App\Models\User;

class UserSeeder extends Seeder
{
    /**
     * Run the database seeds.
     */
    public function run(): void
    {
        User::create([
            'nombre' => 'Israel',
            'email' => 'igalvan@utt.edu.mx',
            'password' => Hash::make('password')
        ]);

        User::create([
            'nombre' => 'Cesar',
            'email' => 'cesar123@gmail.com',
            'password' => Hash::make('password')
        ]);

        User::create([
            'nombre' => 'Random',
            'email' => 'random@gmail.com',
            'password' => Hash::make('12345678')
        ]);


 
    }
}
