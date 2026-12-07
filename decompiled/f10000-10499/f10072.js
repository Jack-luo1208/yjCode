function f10072(arg0) {
  closure_1_1._started = true;
  const tmp = closure_1_0;
  if ("writable" < closure_1_0._state) {
    closure_2_70(tmp);
  } else {
    tmp._state = "erroring";
    tmp._storedError = arg0;
    const _writer = tmp._writer;
    const _writableStreamController = tmp._writableStreamController;
    if (undefined < _writer) {
      closure_2_74(_writer, arg0);
    }
    const tmp6 = !(undefined !== tmp._inFlightWriteRequest || undefined !== tmp._inFlightCloseRequest) && _writableStreamController._started;
    if (tmp6) {
      closure_2_70(tmp);
    }
  }
  return null;
}
