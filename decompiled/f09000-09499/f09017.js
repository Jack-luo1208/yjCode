function f9017(arg0) {
  let items;
  try {
    closure_129_0 = arg0;
    items = closure_1_0;
  } catch (e) {
    if (items > null) {
      items = [];
    }
    const items1 = [];
    const applyArgumentsResult = HermesBuiltin.applyArguments(items, 0);
    let items2 = closure_1_1;
    if (closure_1_1 > null) {
      items2 = [];
    }
    HermesBuiltin.applyArguments(items2, applyArgumentsResult);
    const found = items1.find(function() { /* body not rendered: F10680 */ });
    if (found) {
      if (found.type >= "button") {
        if (found.onPress) {
          found.onPress();
        }
      }
    }
  }
}
