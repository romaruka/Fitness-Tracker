
INSERT INTO exercises (name, category, description, default_sets, default_reps)
SELECT * FROM (SELECT 'Bench Press','Chest','Lie on bench, lower bar to chest and press up.',4,10) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM exercises WHERE name = 'Bench Press');

INSERT INTO exercises (name, category, description, default_sets, default_reps)
SELECT * FROM (SELECT 'Push-Up','Chest','Standard push-up from floor position.',3,15) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM exercises WHERE name = 'Push-Up');

INSERT INTO exercises (name, category, description, default_sets, default_reps)
SELECT * FROM (SELECT 'Pull-Up','Back','Hang from bar and pull body up until chin clears bar.',4,8) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM exercises WHERE name = 'Pull-Up');

INSERT INTO exercises (name, category, description, default_sets, default_reps)
SELECT * FROM (SELECT 'Deadlift','Back','Lift barbell from floor keeping back straight.',4,6) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM exercises WHERE name = 'Deadlift');

INSERT INTO exercises (name, category, description, default_sets, default_reps)
SELECT * FROM (SELECT 'Squat','Legs','Stand with barbell, squat down until thighs are parallel.',4,10) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM exercises WHERE name = 'Squat');

INSERT INTO exercises (name, category, description, default_sets, default_reps)
SELECT * FROM (SELECT 'Lunges','Legs','Step forward and lower back knee toward the floor.',3,12) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM exercises WHERE name = 'Lunges');

INSERT INTO exercises (name, category, description, default_sets, default_reps)
SELECT * FROM (SELECT 'Shoulder Press','Shoulders','Press barbell or dumbbells overhead from shoulder height.',4,10) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM exercises WHERE name = 'Shoulder Press');

INSERT INTO exercises (name, category, description, default_sets, default_reps)
SELECT * FROM (SELECT 'Lateral Raise','Shoulders','Raise dumbbells to sides until arms are parallel to floor.',3,15) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM exercises WHERE name = 'Lateral Raise');

INSERT INTO exercises (name, category, description, default_sets, default_reps)
SELECT * FROM (SELECT 'Plank','Core','Hold push-up position on forearms for time.',3,1) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM exercises WHERE name = 'Plank');

INSERT INTO exercises (name, category, description, default_sets, default_reps)
SELECT * FROM (SELECT 'Crunches','Core','Lie on back, curl shoulders toward knees.',3,20) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM exercises WHERE name = 'Crunches');

INSERT INTO exercises (name, category, description, default_sets, default_reps)
SELECT * FROM (SELECT 'Running','Cardio','Steady-state run at moderate pace.',1,30) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM exercises WHERE name = 'Running');

INSERT INTO exercises (name, category, description, default_sets, default_reps)
SELECT * FROM (SELECT 'Jump Rope','Cardio','Skip rope continuously for cardio benefit.',3,5) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM exercises WHERE name = 'Jump Rope');
