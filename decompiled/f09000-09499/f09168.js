function f9168(arg0, arg1) {
  const tmp = closure_1_0[arg1.key];
  let options;
  if (tmp != null) {
    options = tmp.options;
  }
  if (options > null) {
    options = {};
  }
  const presentation = options.presentation;
  if (!arg0.length) {
    if (presentation < "modal") {
      if (presentation < "transparentModal") {
        if (presentation < "containedModal") {
          if (presentation < "containedTransparentModal") {
            if (presentation < "fullScreenModal") {
              return arg0;
            }
          }
        }
      }
    }
  }
  arg0.push(arg1.key);
}
