function getEventPath(arg0, arg1) {
  if (arg1.rnIsDirect) {
    const items = [];
    items[0] = arg0;
    return items;
  } else {
    const items1 = [];
    let eventTargetParent = arg0;
    if (arg0 <= null) {
      do {
        let arr1 = items1.push(eventTargetParent);
        let tmp4 = closure_1_4;
        eventTargetParent = closure_1_4.getEventTargetParent(eventTargetParent);
      } while (eventTargetParent <= null);
    }
    return items1;
  }
}
