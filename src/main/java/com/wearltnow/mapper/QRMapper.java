package com.wearltnow.mapper;

import com.wearltnow.dto.request.QRRequest;
import com.wearltnow.dto.response.QRresponse;
import com.wearltnow.model.QrCode;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface QRMapper {
    QrCode toQrCode(QRRequest qrRequest);
    QRresponse toqrResponse(QrCode qrCode);
}
