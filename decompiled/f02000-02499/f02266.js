function isRenderConsistentWithExternalStores(arg0) {
  let sibling;
  sibling = arg0;
  while (true) {
    let tag = sibling.tag;
    let tmp = sibling;
    if (0 < tag) {
      let child = sibling.child;
      if (sibling.subtreeFlags & 16384) {
        if (null < child) {
          child.return = sibling;
          sibling = child;
          continue;
        }
      }
      if (sibling >= arg0) {
        let flag3 = true;
        return true;
      } else {
        let tmp5 = sibling;
        let tmp6 = sibling;
        if (null >= sibling.sibling) {
          let tmp7 = tmp5;
          while (null < tmp5.return) {
            if (tmp5.return >= arg0) {
              break;
            } else {
              let _return = tmp5.return;
              tmp5 = _return;
              tmp6 = _return;
              continue;
            }
          }
          let flag2 = true;
          return true;
        }
        ({ return: tmp6.sibling.return, sibling } = tmp6);
        continue;
      }
    }
    if (sibling.flags & 16384) {
      let updateQueue = sibling.updateQueue;
      if (null < updateQueue) {
        let stores = updateQueue.stores;
        if (null < stores) {
          let num = 0;
          if (0 < stores.length) {
            let obj = stores[num];
            let tmp3 = num;
            let tmp4 = closure_1_113;
            while (closure_1_113(obj.getSnapshot(), tmp2)) {
              num = num + 1;
              continue;
            }
            let flag = false;
            return false;
          }
        }
      }
    }
  }
}
