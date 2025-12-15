package br.gov.rj.pcapacitacao.model.mapper;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Clob;
import java.sql.SQLException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.io.IOUtils;

public interface BaseGenericObjectMapper {

	default String toString(Object valor, int pos) {
		final Object retorno = toObject(valor, pos);
		if (retorno == null)
			return null;
		return retorno.toString();
	}

	default String toString(Object valor) {
		if (valor == null)
			return null;
		return valor.toString();
	}

	default String fromClobToString(Object valor, int pos) {

		try {
			Object[] value = (Object[]) valor;
			Clob lob = ((Clob) value[pos]);
			if (lob == null) {
				return null;
			}

			return IOUtils.toString(lob.getCharacterStream());
		} catch (SQLException | IOException e) {
			throw new RuntimeException("fromClobToString", e);
		}
	}

	default Boolean toBooleanFromSimNao(Object valor, int pos) {
		return toBooleanFromString(valor, pos, "S");
	}

	default Boolean toBooleanFromNull(Object valor, int pos) {
		final Object retorno = toObject(valor, pos);
		if (retorno == null)
			return Boolean.FALSE;
		return Boolean.TRUE;
	}

	default Boolean toBooleanFromString(Object valor, int pos, String verdadeiro) {
		final String retorno = toString(valor, pos);
		if (retorno == null)
			return null;
		return retorno.equals(verdadeiro);
	}

	default Long toLong(Object valor, int pos) {
		final Object obj = toObject(valor, pos);
		return toLong(obj);
	}

	default Long toLong(Object valor) {
		if (valor == null)
			return null;

		if (valor instanceof BigInteger) {
			return ((BigInteger) valor).longValue();
		} else if (valor instanceof BigDecimal) {
			return ((BigDecimal) valor).longValue();
		} else {
			return Long.valueOf(valor.toString());
		}
	}

	default Integer toInteger(Object valor, int pos) {
		final Object obj = toObject(valor, pos);
		return toInteger(obj);
	}
	
	default List<Integer> toListInteger(List<Object> valor) {
		
		List<Integer> values= new ArrayList<>();
		for (Object objectValue : valor) {
			values.add(toInteger(objectValue));
		}
		return values;
	}

	default Integer toInteger(Object valor) {
		if (valor == null)
			return null;

		if (valor instanceof BigInteger) {
			return ((BigInteger) valor).intValue();
		} else if (valor instanceof BigDecimal) {
			return ((BigDecimal) valor).intValue();
		} else {
			return Integer.valueOf(valor.toString());
		}
	}

	default BigDecimal toBigDecimal(Object valor, int pos) {
		return ((BigDecimal) toObject(valor, pos));
	}

	default LocalDate toLocalDate(Object valor, int pos) {
		Object object = toObject(valor, pos);
		if (object != null) {
			return Instant.ofEpochMilli(((Date) object).getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
		}
		return null;
	}

	default LocalDateTime toLocalDateTime(Object valor, int pos) {
		Object object = toObject(valor, pos);
		if (object != null) {
			return Instant.ofEpochMilli(((Date) object).getTime()).atZone(ZoneId.systemDefault()).toLocalDateTime();
		}
		return null;
	}

	default ZonedDateTime toZonedDateTime(Object valor, int pos) {
		Object object = toObject(valor, pos);
		if (object != null) {
			Date date = (Date) object;
			return ZonedDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
		}
		return null;
	}

	default Date toDate(Object valor, int pos) {
		return (Date) toObject(valor, pos);
	}

	default Object toObject(Object valor, int pos) {
		if (valor == null)
			return null;
		
		 if (valor instanceof Object[]) {
			 return ((Object[]) valor)[pos];
		 }
		
		return valor;
	}

    default byte[] toByteArray(Object valor, int pos) {
        if (valor == null) {
            return null;
        }

        final Object obj = toObject(valor, pos);

        java.sql.Blob blob = (java.sql.Blob) toObject(valor, pos);

        try {
            InputStream is = blob.getBinaryStream();
            return is.readAllBytes();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
