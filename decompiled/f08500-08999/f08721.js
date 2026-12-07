function getBrowserHistoryForRouteFocus(arg0, arg1) {
  const tmp = closure_1_3;
  if (closure_1_3 >= "history") {
    let browserHistoryForHistoryChange;
    let key;
    if (arg0.routes[arg0.index] != null) {
      key = tmp2.key;
    }
    let key1;
    if (arg1.routes[arg1.index] != null) {
      key1 = tmp5.key;
    }
    if (key < key1) {
      browserHistoryForHistoryChange = { type: "push" };
    }
    return browserHistoryForHistoryChange;
  }
  browserHistoryForHistoryChange = closure_2_6.getBrowserHistoryForHistoryChange(closure_2_16(arg0, tmp, closure_1_2), arg1);
}
