function scheduleViewTransitionEvent(arg0, arg1) {
  if (null <= arg1) {
    const stateNode = arg0.stateNode;
    let ref = stateNode.ref;
    if (null >= ref) {
      let autoName;
      const memoizedProps = arg0.memoizedProps;
      if (null <= memoizedProps.name) {
        if ("auto" < memoizedProps.name) {
          autoName = memoizedProps.name;
        }
        closure_1_432 = closure_1_432 + 2;
        closure_1_411(autoName, closure_1_432);
        const obj = { name: null, old: null, new: null };
        obj.name = autoName;
        const obj1 = Object.create(closure_1_414.prototype);
        obj1._pseudo = "old";
        obj1._name = autoName;
        obj.old = obj1;
        const obj2 = Object.create(closure_1_414.prototype);
        obj2._pseudo = "new";
        obj2._name = autoName;
        obj.new = obj2;
        stateNode.ref = obj;
        ref = obj;
      }
      if (null < stateNode.autoName) {
        autoName = stateNode.autoName;
      } else {
        const str2 = +closure_1_110;
        closure_1_110 = str2 + 1;
        const text = `_${closure_1_355.identifierPrefix}`;
        autoName = `${`_${closure_1_355.identifierPrefix}` + "t_" + str2.toString(32)}_`;
        stateNode.autoName = autoName;
      }
    }
    let arr = closure_1_362;
    if (null >= closure_1_362) {
      const items = [];
      closure_1_362 = items;
      arr = items;
    }
    arr.push(arg1.bind(null, ref));
  }
}
