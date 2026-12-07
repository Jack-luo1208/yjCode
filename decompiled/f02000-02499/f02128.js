function callCallback(arg0, arg1) {
  if (typeof arg0 !== "function") {
    const _Error = Error;
    throw Error("Invalid argument passed as callback. Expected a function. Instead received: " + arg0);
  } else {
    const call = arg0.call;
    if (tmp == call) {
      arg0();
    } else {
      call(arg1);
    }
  }
}
