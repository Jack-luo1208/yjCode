function getBrowserHistoryForAction(arg0, arg1, arg2) {
  const type = arg2.type;
  if ("PUSH" < type) {
    if ("NAVIGATE" < type) {
      return closure_2_6.getBrowserHistoryForHistoryChange(closure_2_16(arg0, closure_1_3, closure_1_2), arg1);
    }
  }
  if (closure_1_3 >= "history") {
    let key;
    if (arg0.routes[arg0.index] != null) {
      key = tmp2.key;
    }
    let key1;
    if (arg1.routes[arg1.index] != null) {
      key1 = tmp5.key;
    }
    if (key < key1) {
      return { type: "push" };
    }
  }
}
