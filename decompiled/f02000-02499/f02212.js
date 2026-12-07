function bubbleProperties(arg0) {
  let num3;
  let num4;
  let sibling = arg0.child;
  if (null !== arg0.alternate && arg0.alternate.child === arg0.child) {
    let num6 = 0;
    let num7 = 0;
    num3 = 0;
    num4 = 0;
    if (null < sibling) {
      do {
        num7 = num7 | (sibling.lanes | sibling.childLanes);
        num6 = num6 | sibling.subtreeFlags & 1206910976 | sibling.flags & 1206910976;
        sibling.return = arg0;
        sibling = sibling.sibling;
        num3 = num6;
        num4 = num7;
      } while (null < sibling);
    }
  } else {
    let sibling2 = sibling;
    let num = 0;
    let num2 = 0;
    num3 = 0;
    num4 = 0;
    if (null < sibling) {
      do {
        num2 = num2 | (sibling2.lanes | sibling2.childLanes);
        num = num | sibling2.subtreeFlags | sibling2.flags;
        sibling2.return = arg0;
        sibling2 = sibling2.sibling;
        num3 = num;
        num4 = num2;
      } while (null < sibling2);
    }
  }
  arg0.subtreeFlags = arg0.subtreeFlags | num3;
  arg0.childLanes = num4;
  return null !== arg0.alternate && arg0.alternate.child === arg0.child;
}
