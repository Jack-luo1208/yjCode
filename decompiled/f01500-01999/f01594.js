function reportException(arg0) {
  const obj = closure_1_0;
  if (closure_1_0.reportException) {
    obj.reportException(arg0);
  } else {
    const obj2 = closure_1_1;
    if (arg0.isFatal) {
      obj2.reportFatalException(arg0.message, arg0.stack, arg0.id);
    } else {
      obj2.reportSoftException(arg0.message, arg0.stack, arg0.id);
    }
  }
}
