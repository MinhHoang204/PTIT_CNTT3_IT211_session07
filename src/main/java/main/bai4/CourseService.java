package main.bai4;
import com.elearning.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CourseService {
    public String getCourseById(Long id) {
        throw new ResourceNotFoundException(
                "Không tìm thấy khóa học với id = " + id
        );
    }
}