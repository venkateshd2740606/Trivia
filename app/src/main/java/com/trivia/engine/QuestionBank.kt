package com.trivia.engine

import com.trivia.domain.model.TriviaCategory
import com.trivia.domain.model.TriviaQuestion

object QuestionBank {

    val all: List<TriviaQuestion> = listOf(
        // Science (12)
        q(1, TriviaCategory.SCIENCE, "What planet is known as the Red Planet?", listOf("Venus", "Mars", "Jupiter", "Saturn"), 1),
        q(2, TriviaCategory.SCIENCE, "What gas do plants absorb from the atmosphere?", listOf("Oxygen", "Nitrogen", "Carbon dioxide", "Hydrogen"), 2),
        q(3, TriviaCategory.SCIENCE, "What is the chemical symbol for gold?", listOf("Go", "Gd", "Au", "Ag"), 2),
        q(4, TriviaCategory.SCIENCE, "How many bones are in the adult human body?", listOf("186", "206", "226", "256"), 1),
        q(5, TriviaCategory.SCIENCE, "What force keeps us on the ground?", listOf("Magnetism", "Friction", "Gravity", "Inertia"), 2),
        q(6, TriviaCategory.SCIENCE, "What is the hardest natural substance?", listOf("Quartz", "Diamond", "Topaz", "Ruby"), 1),
        q(7, TriviaCategory.SCIENCE, "What organ pumps blood through the body?", listOf("Liver", "Heart", "Lungs", "Kidney"), 1),
        q(8, TriviaCategory.SCIENCE, "What is the speed of light approximately?", listOf("300,000 km/s", "30,000 km/s", "3,000 km/s", "3,000,000 km/s"), 0),
        q(9, TriviaCategory.SCIENCE, "What particle has a positive charge?", listOf("Electron", "Neutron", "Proton", "Photon"), 2),
        q(10, TriviaCategory.SCIENCE, "What is H2O commonly known as?", listOf("Salt", "Water", "Sugar", "Oxygen"), 1),
        q(11, TriviaCategory.SCIENCE, "Which planet has the most moons?", listOf("Earth", "Mars", "Jupiter", "Mercury"), 2),
        q(12, TriviaCategory.SCIENCE, "What vitamin do we get from sunlight?", listOf("Vitamin A", "Vitamin B", "Vitamin C", "Vitamin D"), 3),

        // History (12)
        q(13, TriviaCategory.HISTORY, "Who was the first President of the United States?", listOf("Jefferson", "Washington", "Lincoln", "Adams"), 1),
        q(14, TriviaCategory.HISTORY, "In which year did World War II end?", listOf("1943", "1944", "1945", "1946"), 2),
        q(15, TriviaCategory.HISTORY, "Which ancient wonder was in Egypt?", listOf("Colossus", "Great Pyramid", "Hanging Gardens", "Lighthouse"), 1),
        q(16, TriviaCategory.HISTORY, "Who discovered America in 1492?", listOf("Magellan", "Columbus", "Cook", "Drake"), 1),
        q(17, TriviaCategory.HISTORY, "What wall divided Berlin during the Cold War?", listOf("Great Wall", "Berlin Wall", "Iron Curtain", "Hadrian's Wall"), 1),
        q(18, TriviaCategory.HISTORY, "Which empire built the Colosseum?", listOf("Greek", "Roman", "Ottoman", "Persian"), 1),
        q(19, TriviaCategory.HISTORY, "Who wrote the Declaration of Independence?", listOf("Franklin", "Jefferson", "Washington", "Hamilton"), 1),
        q(20, TriviaCategory.HISTORY, "What year did the Titanic sink?", listOf("1905", "1912", "1918", "1923"), 1),
        q(21, TriviaCategory.HISTORY, "Which civilization built Machu Picchu?", listOf("Aztec", "Maya", "Inca", "Olmec"), 2),
        q(22, TriviaCategory.HISTORY, "Who was known as the Maid of Orléans?", listOf("Cleopatra", "Joan of Arc", "Elizabeth I", "Catherine"), 1),
        q(23, TriviaCategory.HISTORY, "The Renaissance began in which country?", listOf("France", "England", "Italy", "Spain"), 2),
        q(24, TriviaCategory.HISTORY, "Which ship brought Pilgrims to America?", listOf("Santa Maria", "Mayflower", "Endeavour", "Victory"), 1),

        // Sports (12)
        q(25, TriviaCategory.SPORTS, "How many players are on a soccer team on the field?", listOf("9", "10", "11", "12"), 2),
        q(26, TriviaCategory.SPORTS, "In which sport is the Stanley Cup awarded?", listOf("Baseball", "Hockey", "Basketball", "Football"), 1),
        q(27, TriviaCategory.SPORTS, "How many rings are on the Olympic flag?", listOf("4", "5", "6", "7"), 1),
        q(28, TriviaCategory.SPORTS, "What country hosted the 2016 Summer Olympics?", listOf("China", "UK", "Brazil", "Russia"), 2),
        q(29, TriviaCategory.SPORTS, "In tennis, what is a score of zero called?", listOf("Nil", "Love", "Zero", "Blank"), 1),
        q(30, TriviaCategory.SPORTS, "Which sport uses a shuttlecock?", listOf("Squash", "Badminton", "Tennis", "Cricket"), 1),
        q(31, TriviaCategory.SPORTS, "How long is a marathon in miles?", listOf("20.2", "24.2", "26.2", "28.2"), 2),
        q(32, TriviaCategory.SPORTS, "Which country won the 2018 FIFA World Cup?", listOf("Brazil", "Germany", "France", "Argentina"), 2),
        q(33, TriviaCategory.SPORTS, "In basketball, how many points is a free throw?", listOf("1", "2", "3", "4"), 0),
        q(34, TriviaCategory.SPORTS, "What sport is played at Wimbledon?", listOf("Golf", "Cricket", "Tennis", "Rugby"), 2),
        q(35, TriviaCategory.SPORTS, "How many holes are on a standard golf course?", listOf("9", "12", "18", "24"), 2),
        q(36, TriviaCategory.SPORTS, "Which NFL team has won the most Super Bowls?", listOf("Cowboys", "Patriots", "Steelers", "Packers"), 2),

        // Geography (12)
        q(37, TriviaCategory.GEOGRAPHY, "What is the capital of France?", listOf("Lyon", "Marseille", "Paris", "Nice"), 2),
        q(38, TriviaCategory.GEOGRAPHY, "Which is the largest ocean on Earth?", listOf("Atlantic", "Indian", "Pacific", "Arctic"), 2),
        q(39, TriviaCategory.GEOGRAPHY, "What is the longest river in the world?", listOf("Amazon", "Nile", "Yangtze", "Mississippi"), 1),
        q(40, TriviaCategory.GEOGRAPHY, "Which country has the largest population?", listOf("USA", "India", "China", "Brazil"), 1),
        q(41, TriviaCategory.GEOGRAPHY, "What is the smallest country in the world?", listOf("Monaco", "Vatican City", "San Marino", "Liechtenstein"), 1),
        q(42, TriviaCategory.GEOGRAPHY, "Mount Everest is located in which mountain range?", listOf("Alps", "Andes", "Himalayas", "Rockies"), 2),
        q(43, TriviaCategory.GEOGRAPHY, "What is the capital of Japan?", listOf("Osaka", "Kyoto", "Tokyo", "Hiroshima"), 2),
        q(44, TriviaCategory.GEOGRAPHY, "Which desert is the largest hot desert?", listOf("Gobi", "Sahara", "Kalahari", "Arabian"), 1),
        q(45, TriviaCategory.GEOGRAPHY, "What country is known as the Land of the Rising Sun?", listOf("China", "Korea", "Japan", "Thailand"), 2),
        q(46, TriviaCategory.GEOGRAPHY, "Which continent is the Sahara Desert on?", listOf("Asia", "Africa", "Australia", "South America"), 1),
        q(47, TriviaCategory.GEOGRAPHY, "What is the capital of Australia?", listOf("Sydney", "Melbourne", "Canberra", "Perth"), 2),
        q(48, TriviaCategory.GEOGRAPHY, "Which river flows through Egypt?", listOf("Amazon", "Nile", "Danube", "Ganges"), 1),

        // Entertainment (12)
        q(49, TriviaCategory.ENTERTAINMENT, "Who played Jack in Titanic?", listOf("Brad Pitt", "Leonardo DiCaprio", "Tom Cruise", "Johnny Depp"), 1),
        q(50, TriviaCategory.ENTERTAINMENT, "What is the highest-grossing film of all time (unadjusted)?", listOf("Avatar", "Avengers: Endgame", "Titanic", "Star Wars"), 0),
        q(51, TriviaCategory.ENTERTAINMENT, "Which band sang 'Bohemian Rhapsody'?", listOf("The Beatles", "Queen", "Led Zeppelin", "Pink Floyd"), 1),
        q(52, TriviaCategory.ENTERTAINMENT, "Who created the character Harry Potter?", listOf("Tolkien", "Rowling", "Lewis", "Martin"), 1),
        q(53, TriviaCategory.ENTERTAINMENT, "What TV show features dragons and the Iron Throne?", listOf("Vikings", "Game of Thrones", "The Witcher", "Rome"), 1),
        q(54, TriviaCategory.ENTERTAINMENT, "Which Disney movie features Elsa and Anna?", listOf("Tangled", "Frozen", "Moana", "Brave"), 1),
        q(55, TriviaCategory.ENTERTAINMENT, "Who is known as the King of Pop?", listOf("Elvis", "Prince", "Michael Jackson", "Madonna"), 2),
        q(56, TriviaCategory.ENTERTAINMENT, "What instrument has 88 keys?", listOf("Guitar", "Violin", "Piano", "Flute"), 2),
        q(57, TriviaCategory.ENTERTAINMENT, "Which superhero is known as the Dark Knight?", listOf("Superman", "Batman", "Spider-Man", "Iron Man"), 1),
        q(58, TriviaCategory.ENTERTAINMENT, "What animated film features a clownfish named Nemo?", listOf("Shrek", "Finding Nemo", "Toy Story", "Up"), 1),
        q(59, TriviaCategory.ENTERTAINMENT, "Who directed Jurassic Park?", listOf("Cameron", "Spielberg", "Nolan", "Scorsese"), 1),
        q(60, TriviaCategory.ENTERTAINMENT, "Which streaming service created Stranger Things?", listOf("Hulu", "Netflix", "Disney+", "Amazon"), 1)
    )

    fun byCategory(category: TriviaCategory): List<TriviaQuestion> =
        all.filter { it.category == category }

    fun byId(id: Int): TriviaQuestion? = all.find { it.id == id }

    private fun q(
        id: Int,
        category: TriviaCategory,
        question: String,
        options: List<String>,
        correctIndex: Int
    ) = TriviaQuestion(id, category, question, options, correctIndex)
}
