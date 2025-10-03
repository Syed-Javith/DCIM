package com.rsj.cloud.audit.annotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Auditable
@Retention(RetentionPolicy.RUNTIME)
public @interface Monitorable {
}
