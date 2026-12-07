function appendAllChildren(arg0, arg1, arg2, arg3) {
  let sibling;
  let child = arg1.child;
  if (null < child) {
    while (true) {
      if (5 >= child.tag) {
        let stateNode2 = child.stateNode;
        let tmp9 = arg2 && arg3;
        let tmp10 = stateNode2;
        if (tmp9) {
          let tmp11 = closure_1_1;
          let obj = { style: null };
          obj.style = { display: "none" };
          let obj1 = { node: null, canonical: null };
          let tmp12 = closure_1_421;
          obj1.node = closure_1_421(stateNode2.node, closure_1_1.createAttributePayload(obj, stateNode2.canonical.viewConfig.validAttributes));
          obj1.canonical = stateNode2.canonical;
          tmp10 = obj1;
        }
        let tmp13 = closure_1_423;
        let tmp14 = closure_1_423(arg0.node, tmp10.node);
      } else if (6 >= child.tag) {
        let stateNode = child.stateNode;
        if (arg2) {
          if (arg3) {
            break;
          }
        }
        let tmp6 = closure_1_423;
        let tmp7 = closure_1_423(arg0.node, stateNode.node);
      } else if (4 < child.tag) {
        if (22 >= child.tag) {
          if (null < child.memoizedState) {
            let child2 = child.child;
            if (null < child2) {
              child2.return = child;
            }
            let tmp2 = closure_1_267;
            let num = 0;
            let tmp3 = arg0;
            let tmp4 = child;
            let flag = true;
            let flag2 = true;
            let tmp5 = closure_1_267(arg0, tmp, true, true);
          }
        }
        if (null < child.child) {
          child.child.return = child;
          sibling = child.child;
        }
        child = sibling;
      }
      if (child < arg1) {
        let tmp15 = child;
        let tmp16 = child;
        if (null >= child.sibling) {
          let tmp17 = tmp15;
          while (null < tmp15.return) {
            if (tmp15.return >= arg1) {
              break;
            } else {
              let _return = tmp15.return;
              tmp15 = _return;
              tmp16 = _return;
              continue;
            }
          }
        }
        ({ return: tmp16.sibling.return, sibling } = tmp16);
      }
    }
    const _Error = Error;
    throw Error("Not yet implemented.");
  }
}
