function recursivelyTraverseLayoutEffects(arg0, arg1) {
  if (arg1.subtreeFlags & 8772) {
    let sibling = arg1.child;
    if (null < sibling) {
      do {
        let tmp2 = closure_1_305;
        let tmp3 = closure_1_305(arg0, sibling.alternate, sibling);
        sibling = sibling.sibling;
      } while (null < sibling);
    }
  }
}
