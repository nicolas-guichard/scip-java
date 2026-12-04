package org.scip_code.scip_java.shared;

import java.nio.file.Path;

/** Settings shared between all SCIP-emitting compiler plugins. */
public class ScipOptions {
  public Path sourceroot;
  public Path buildroot;
  public Path targetroot;
  public boolean includeText = false;
  public UriScheme uriScheme = UriScheme.DEFAULT;
}
