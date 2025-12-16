-- Create Interviewer table
CREATE TABLE IF NOT EXISTS interviewers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create Interviewer Availability table
CREATE TABLE IF NOT EXISTS interviewer_availability (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    interviewer_id BIGINT NOT NULL,
    day_of_week INT NOT NULL, -- 1 (Monday) to 7 (Sunday)
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    max_interviews_per_slot INT NOT NULL DEFAULT 1,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (interviewer_id) REFERENCES interviewers(id) ON DELETE CASCADE,
    UNIQUE KEY uk_interviewer_day_time (interviewer_id, day_of_week, start_time, end_time)
);

-- Create Interview Slots table
CREATE TABLE IF NOT EXISTS interview_slots (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    interviewer_availability_id BIGINT NOT NULL,
    date DATE NOT NULL,
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL,
    max_candidates INT NOT NULL,
    available_slots INT NOT NULL,
    status ENUM('AVAILABLE', 'BOOKED', 'CANCELLED') NOT NULL DEFAULT 'AVAILABLE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (interviewer_availability_id) REFERENCES interviewer_availability(id) ON DELETE CASCADE,
    INDEX idx_slot_datetime (date, start_time, end_time)
);

-- Create Candidates table
CREATE TABLE IF NOT EXISTS candidates (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create Interview Bookings table
CREATE TABLE IF NOT EXISTS interview_bookings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    interview_slot_id BIGINT NOT NULL,
    candidate_id BIGINT NOT NULL,
    status ENUM('SCHEDULED', 'COMPLETED', 'CANCELLED', 'NO_SHOW') NOT NULL DEFAULT 'SCHEDULED',
    meeting_link VARCHAR(255),
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (interview_slot_id) REFERENCES interview_slots(id) ON DELETE CASCADE,
    FOREIGN KEY (candidate_id) REFERENCES candidates(id) ON DELETE CASCADE,
    UNIQUE KEY uk_slot_candidate (interview_slot_id, candidate_id)
);

-- Create an index for faster lookups on interview bookings
CREATE INDEX idx_interview_booking_status ON interview_bookings(status);
CREATE INDEX idx_interview_booking_candidate ON interview_bookings(candidate_id);
