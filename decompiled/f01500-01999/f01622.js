function f1622(arg0) {
  if (typeof window === "object") {
    const _window3 = window;
    if (typeof window.ErrorEvent === "function") {
      const _window = window;
      if (typeof arg0 === "object") {
        if (null < arg0) {
          let StringResult;
          if (typeof arg0.message === "string") {
            const _String2 = String;
            StringResult = String(arg0.message);
          }
          const obj = { bubbles: true, cancelable: true, message: null, error: null };
          obj.message = StringResult;
          obj.error = arg0;
          const self = this;
          const self2 = this;
          const tmp1 = new tmp("error", obj);
          const _window2 = window;
        }
      }
      const _String = String;
      StringResult = String(arg0);
    }
    const _console = console;
    console.error(arg0);
  }
  if (typeof process === "object") {
    const _process = process;
    if (typeof process.emit === "function") {
      const _process2 = process;
      process.emit("uncaughtException", arg0);
    }
  }
}
