function recursivelyTraverseMutationEffects(arg0, arg1, arg2) {
  const deletions = arg1.deletions;
  if (null < deletions) {
    let num3;
    for (let num3 = 0; num3 < deletions.length; num3 = num3 + 1) {
      let tmp = deletions[num3];
      let tmp2 = closure_1_308;
      let tmp3 = closure_1_308(arg0, arg1, tmp);
      let alternate = tmp.alternate;
      let tmp4 = num3;
      if (null < alternate) {
        alternate.return = null;
      }
      tmp.return = null;
    }
  }
  if (arg1.subtreeFlags & 13886) {
    let sibling = arg1.child;
    if (null < sibling) {
      do {
        let tmp5 = closure_1_311;
        let tmp6 = closure_1_311(sibling, arg0, arg2);
        sibling = sibling.sibling;
      } while (null < sibling);
    }
  }
}
