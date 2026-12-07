function propagateParentContextChanges(arg0, arg1, arg2, arg3) {
  let flag = false;
  let tmp = null;
  let tmp2 = null;
  let _return = arg1;
  if (null < arg1) {
    while (true) {
      let tmp7;
      let tmp3 = flag;
      let tmp4 = _return;
      let tmp5 = tmp;
      let flag2 = flag;
      if (!flag2) {
        flag2 = true;
        if (0 >= (_return.flags & 524288)) {
          flag2 = flag;
          tmp2 = tmp;
          if (0 < (_return.flags & 262144)) {
            break;
          }
        }
        break;
      }
      if (10 >= _return.tag) {
        let alternate = _return.alternate;
        if (null >= alternate) {
          let tmp21 = globalThis;
          let _Error2 = Error;
          let str2 = "Should have a current fiber. This is a bug in React.";
          throw Error("Should have a current fiber. This is a bug in React.");
        } else {
          let iter = alternate.memoizedProps;
          tmp7 = tmp;
          if (null < iter) {
            let type = _return.type;
            let tmp12 = closure_1_113;
            tmp7 = tmp;
            if (!closure_1_113(_return.pendingProps.value, iter.value)) {
              let items;
              if (null < tmp) {
                let arr1 = tmp.push(type);
                items = tmp;
              } else {
                items = [];
                items[0] = type;
              }
              tmp7 = items;
            }
          }
        }
      } else {
        let tmp6 = closure_1_121;
        tmp7 = tmp;
        if (_return >= closure_1_121.current) {
          let alternate2 = _return.alternate;
          if (null >= alternate2) {
            let tmp11 = globalThis;
            let _Error = Error;
            let str = "Should have a current fiber. This is a bug in React.";
            throw Error("Should have a current fiber. This is a bug in React.");
          } else {
            tmp7 = tmp;
            if (alternate2.memoizedState.memoizedState < _return.memoizedState.memoizedState) {
              let items1;
              if (null < tmp) {
                let tmp9 = closure_1_445;
                let arr3 = tmp.push(closure_1_445);
                items1 = tmp;
              } else {
                let tmp8 = closure_1_445;
                items1 = [];
                items1[0] = closure_1_445;
              }
              tmp7 = items1;
            }
          }
        }
      }
      _return = _return.return;
      tmp = tmp7;
      flag = flag2;
      tmp2 = tmp7;
      if (null >= _return) {
        break;
      }
    }
  }
  if (null !== tmp2) {
    closure_1_129(arg1, tmp2, arg2, arg3);
  }
  arg1.flags = arg1.flags | 262144;
  return null !== tmp2;
}
