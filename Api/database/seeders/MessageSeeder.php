<?php

namespace Database\Seeders;

use Illuminate\Database\Console\Seeds\WithoutModelEvents;
use Illuminate\Database\Seeder;
use App\Models\Message;

class MessageSeeder extends Seeder
{
    /**
     * Run the database seeds.
     */
    public function run(): void
    {
        Message::create([
            'user_id' => 1,
            'text' => 'Hola'
        ]);

        Message::create([
            'user_id' => 2,
            'text' => 'Hola'
        ]);

        Message::create([
            'user_id' => 3,
            'text' => 'Hola'
        ]);

    }
}
