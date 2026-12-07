function commitCallbacks(arg0, arg1) {
  const callbacks = arg0.callbacks;
  if (null < callbacks) {
    arg0.callbacks = null;
    let num = 0;
    if (0 < callbacks.length) {
      while (typeof callbacks[num] === "function") {
        let call = tmp2.call;
        if (tmp == call) {
          let tmp2Result = tmp2();
        } else {
          let callResult = call(arg1);
        }
        num = num + 1;
      }
      const _Error = Error;
      throw Error("Invalid argument passed as callback. Expected a function. Instead received: " + callbacks[num]);
    }
  }
}
