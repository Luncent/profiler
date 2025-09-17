package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Image;
import by.javaguru.profiler.usecasses.dto.ImageDto;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-16T15:33:32+0300",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.14 (JetBrains s.r.o.)"
)
@Component
public class ImageMapperImpl implements ImageMapper {

    @Override
    public ImageDto imageToImageDto(Image image) {
        if ( image == null ) {
            return null;
        }

        String uuid = null;

        uuid = image.getUuid();

        ImageDto imageDto = new ImageDto( uuid );

        return imageDto;
    }
}
