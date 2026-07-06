
-- To WRITE FOREIGN KEY
-- DID INT,
--    FOREIGN KEY(DID) REFERENCES DEPARTMENT(DID)
create table users(user_id int primary key auto_increment,
                   user_name varchar(20),
                   created_at timestamp default current_timestamp,
                   updated_at timestamp default current_timestamp,
                   active_yn int default 1
                    );

create table events(event_id int primary key auto_increment,
                   event_name varchar(20),
                   event_date timestamp,
                   total_seats int,
                   created_at timestamp default current_timestamp
                    );

--                   ENUM is a database data type
--                   It means:
--                   This column can store ONLY one value from a fixed list
--                   enum SeatStatus {
--                       AVAILABLE,
--                       BOOKED
--                   }


create table seats(seat_id int primary key auto_increment,
                   event_id int ,
                   foreign key (event_id) references events(event_id),
                   seat_number varchar(10),
                   seat_status enum('AVAILABLE','BOOKED'),
                   created_at timestamp default current_timestamp
                    );

create table bookings(booking_id int primary key auto_increment,
                      user_id int ,
                      foreign key (user_id) references users(user_id),
                      event_id int ,
                      foreign key (event_id) references events(event_id),
                      seat_id int ,
                      foreign key (seat_id) references seats(seat_id),
                      booking_status enum('CONFIRMED','FAILED','CANCELLED','REFUNDED'),
                      booking_time timestamp default current_timestamp
                    );

create table booking_logs(log_id int primary key auto_increment,
                          booking_id int null ,
                          user_id int ,
                          foreign key (user_id) references users(user_id),
                          foreign key (booking_id) references bookings(booking_id),
                          seat_id int ,
                          foreign key (seat_id) references seats(seat_id),
--                        action here means what step or operation occurred during the booking process.
                          action enum('ATTEMPT','LOCK_ACQUIRED','SUCCESS','FAILED','CANCEL','REFUND'),
                          message varchar(255),
                          thread_name varchar(100),
                          log_time timestamp default current_timestamp
                          );


