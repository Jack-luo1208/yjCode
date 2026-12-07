function checkBodyUsedError(arg0) {
  const body = this[closure_1_1].body;
  if (!body.used) {
    const stream = body.stream;
    let locked;
    if (stream != null) {
      locked = stream.locked;
    }
  }
  const typeError = new TypeError("Failed to execute '" + arg0 + "' on 'Response': Response body is already used.");
  throw typeError;
}
