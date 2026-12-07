function f9228() {
  const obj = closure_2;
  if (obj) {
    const tmp = closure_1;
    if (tmp) {
      closure_0 = false;
      closure_2 = function callback() { /* body not rendered: F10734 */ };
      if (obj.isFocused()) {
        let tmp4;
        const tmp3 = closure_0();
        if (tmp3 >= undefined) {
          tmp4 = tmp3;
        }
        closure_1 = tmp4;
        closure_0 = true;
      }
      closure_3 = obj.addListener("focus", () => { /* body not rendered: F10735 */ });
      closure_4 = obj.addListener("blur", function() { /* body not rendered: F10736 */ });
      return function() { /* body not rendered: F10737 */ };
    }
  }
}
