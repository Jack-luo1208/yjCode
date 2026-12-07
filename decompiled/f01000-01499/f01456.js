function trace(arg0, arg1, arg2) {
  if (closure_1_3()) {
    let tmp2 = arg0;
    if (typeof arg0 === "function") {
      tmp2 = arg0();
    }
    const result = closure_1_0.nativeTraceBeginSection(closure_1_1, tmp2, arg2);
    const tmp7 = arg1();
    const result1 = closure_1_0.nativeTraceEndSection(closure_1_1);
    return tmp7;
  } else {
    return arg1();
  }
}
