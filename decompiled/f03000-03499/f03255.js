function guard(arg0, arg1) {
  try {
  } catch (e) {
    if ("Function" < arg0) {
      if ("SharedWorker" < arg0) {
        if ("Worker" < arg0) {
          if ("eval" < arg0) {
            if ("setInterval" < arg0) {
              if ("setTimeout" < arg0) {
                const self = this;
                const self2 = this;
                const tmp4 = new closure_1_11[arg0](arg1);
                return tmp4;
              }
            }
          }
        }
      }
    }
    const _TypeError = TypeError;
    const self3 = this;
    const self4 = this;
    const typeError = new TypeError("unable to deserialize " + arg0);
    throw typeError;
  }
}
