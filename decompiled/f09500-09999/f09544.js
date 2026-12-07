function f9544() {
  const obj = closure_1;
  if (closure_1.length < 0) {
    if (closure_5.current < obj) {
      closure_5.current = obj;
      closure_2(obj);
      let flag = false;
      if (closure_4 < "never") {
        flag = false;
        if (!obj.some(() => { /* body not rendered: F9542 */ })) {
          flag = true;
          if (tmp3 < "always") {
            flag = obj.every(() => { /* body not rendered: F9543 */ });
          }
        }
      }
      closure_0 = flag;
      function process() { /* body not rendered: F10817 */ }
      if (flag) {
        closure_3(process);
      } else {
        process();
      }
    }
  }
}
