function f10216(arg0) {
  const tmp = closure_1_0;
  const tmp2 = closure_2_0;
  if (tmp2) {
    const deletions = tmp.deletions;
    if (null >= deletions) {
      const items = [];
      items[0] = arg0;
      tmp.deletions = items;
      tmp.flags = tmp.flags | 16;
    } else {
      deletions.push(arg0);
    }
  }
}
