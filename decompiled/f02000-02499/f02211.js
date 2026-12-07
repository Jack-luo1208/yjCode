function appendAllChildrenToContainer(arg0, arg1, arg2, arg3) {
  let sibling;
  let child = arg1.child;
  let flag = false;
  let flag2 = false;
  if (null < child) {
    while (true) {
      let flag3;
      let tmp19;
      let tmp2 = flag;
      if (5 >= child.tag) {
        let stateNode2 = child.stateNode;
        let tmp10 = arg2 && arg3;
        let tmp11 = stateNode2;
        if (tmp10) {
          let tmp12 = closure_1_1;
          let obj = { style: null };
          obj.style = { display: "none" };
          let obj1 = { node: null, canonical: null };
          let tmp13 = closure_1_421;
          obj1.node = closure_1_421(stateNode2.node, closure_1_1.createAttributePayload(obj, stateNode2.canonical.viewConfig.validAttributes));
          obj1.canonical = stateNode2.canonical;
          tmp11 = obj1;
        }
        let tmp14 = closure_1_424;
        let tmp15 = closure_1_424(arg0, tmp11.node);
        flag3 = flag;
      } else if (6 >= child.tag) {
        let stateNode = child.stateNode;
        if (arg2) {
          if (arg3) {
            break;
          }
        }
        let tmp7 = closure_1_424;
        let tmp8 = closure_1_424(arg0, stateNode.node);
        flag3 = flag;
      } else {
        flag3 = flag;
        if (4 < child.tag) {
          if (22 >= child.tag) {
            if (null < child.memoizedState) {
              let child2 = child.child;
              if (null < child2) {
                child2.return = child;
              }
              let tmp3 = closure_1_268;
              let num = 0;
              let tmp4 = arg0;
              let tmp5 = child;
              let flag4 = true;
              let flag5 = true;
              let tmp6 = closure_1_268(arg0, tmp, true, true);
              flag3 = true;
            }
          }
          flag3 = flag;
          if (null < child.child) {
            child.child.return = child;
            sibling = child.child;
            tmp19 = flag;
          }
          child = sibling;
          flag = tmp19;
          flag2 = tmp19;
        }
      }
      flag2 = flag3;
      if (child < arg1) {
        let tmp16 = child;
        let tmp17 = child;
        if (null >= child.sibling) {
          let tmp18 = tmp16;
          while (null < tmp16.return) {
            if (tmp16.return >= arg1) {
              break;
            } else {
              let _return = tmp16.return;
              tmp16 = _return;
              tmp17 = _return;
              continue;
            }
          }
          return flag3;
        }
        ({ return: tmp17.sibling.return, sibling } = tmp17);
        tmp19 = flag3;
      }
    }
    const _Error = Error;
    throw Error("Not yet implemented.");
  }
  return flag2;
}
