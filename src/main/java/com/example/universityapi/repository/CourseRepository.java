package com.example.universityapi.repository;

import com.example.universityapi.model.Course;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CourseRepository {
    private final JdbcTemplate jdbc;

    public CourseRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Course> mapper = (rs, rowNum) -> {
        Course c = new Course();
        c.id = rs.getInt("id");
        c.name = rs.getString("name");
        c.credits = rs.getInt("credits");
        c.semester = rs.getInt("semester");
        return c;
    };

    public List<Course> findAll() {
        return jdbc.query(
                "SELECT id, name, credits, semester FROM public.courses ORDER BY id",
                mapper
        );
    }

    public Course findById(int id) {
        return jdbc.queryForObject(
                "SELECT id, name, credits, semester FROM public.courses WHERE id = ?",
                mapper,
                id
        );
    }

    public int insert(Course c) {
        return jdbc.update(
                "INSERT INTO public.courses(name, credits, semester) VALUES (?, ?, ?)",
                c.name, c.credits, c.semester
        );
    }
    public int delete(int id) {
        return jdbc.update(
                "DELETE FROM public.courses WHERE id = ?",
                id
        );
    }
    public int update(int id, Course c) {
        return jdbc.update(
                "UPDATE public.courses SET name = ?, credits = ?, semester = ? WHERE id = ?",
                c.name, c.credits, c.semester, id
        );
    }


}
