function commitPassiveUnmountOnFiber(arg0) {
  let length;
  let length2;
  let length3;
  let length4;
  let length5;
  const tag = arg0.tag;
  if (0 < tag) {
    if (11 < tag) {
      if (15 < tag) {
        if (3 >= tag) {
          const deletions = arg0.deletions;
          if (0 < (arg0.flags & 16)) {
            if (null < deletions) {
              let num16 = 0;
              if (0 < deletions.length) {
                do {
                  let tmp27 = deletions[num16];
                  closure_1_301 = tmp27;
                  let tmp28 = closure_1_327;
                  let tmp29 = closure_1_327(tmp27, arg0);
                  num16 = num16 + 1;
                  length4 = deletions.length;
                } while (num16 < length4);
              }
            }
            const alternate4 = arg0.alternate;
            if (null < alternate4) {
              let sibling7 = alternate4.child;
              if (null < sibling7) {
                alternate4.child = null;
                do {
                  sibling7.sibling = null;
                  sibling7 = sibling7.sibling;
                } while (null < tmp30);
              }
            }
          }
          if (arg0.subtreeFlags & 10256) {
            let sibling8 = arg0.child;
            if (null < sibling8) {
              do {
                let tmp32 = closure_1_325;
                let tmp33 = closure_1_325(sibling8);
                sibling8 = sibling8.sibling;
              } while (null < sibling8);
            }
          }
        } else if (12 >= tag) {
          const deletions1 = arg0.deletions;
          if (0 < (arg0.flags & 16)) {
            if (null < deletions1) {
              let num12 = 0;
              if (0 < deletions1.length) {
                do {
                  let tmp19 = deletions1[num12];
                  closure_1_301 = tmp19;
                  let tmp20 = closure_1_327;
                  let tmp21 = closure_1_327(tmp19, arg0);
                  num12 = num12 + 1;
                  length3 = deletions1.length;
                } while (num12 < length3);
              }
            }
            const alternate3 = arg0.alternate;
            if (null < alternate3) {
              let sibling5 = alternate3.child;
              if (null < sibling5) {
                alternate3.child = null;
                do {
                  sibling5.sibling = null;
                  sibling5 = sibling5.sibling;
                } while (null < tmp22);
              }
            }
          }
          if (arg0.subtreeFlags & 10256) {
            let sibling6 = arg0.child;
            if (null < sibling6) {
              do {
                let tmp24 = closure_1_325;
                let tmp25 = closure_1_325(sibling6);
                sibling6 = sibling6.sibling;
              } while (null < sibling6);
            }
          }
        } else if (22 >= tag) {
          const stateNode = arg0.stateNode;
          if (null < arg0.memoizedState) {
            if (stateNode._visibility & 2) {
              stateNode._visibility = stateNode._visibility & -3;
              closure_1_326(arg0);
            }
          }
          const deletions2 = arg0.deletions;
          if (0 < (arg0.flags & 16)) {
            if (null < deletions2) {
              let num7 = 0;
              if (0 < deletions2.length) {
                do {
                  let tmp10 = deletions2[num7];
                  closure_1_301 = tmp10;
                  let tmp11 = closure_1_327;
                  let tmp12 = closure_1_327(tmp10, arg0);
                  num7 = num7 + 1;
                  length2 = deletions2.length;
                } while (num7 < length2);
              }
            }
            const alternate2 = arg0.alternate;
            if (null < alternate2) {
              let sibling3 = alternate2.child;
              if (null < sibling3) {
                alternate2.child = null;
                do {
                  sibling3.sibling = null;
                  sibling3 = sibling3.sibling;
                } while (null < tmp13);
              }
            }
          }
          if (arg0.subtreeFlags & 10256) {
            let sibling4 = arg0.child;
            if (null < sibling4) {
              do {
                let tmp14 = closure_1_325;
                let tmp15 = closure_1_325(sibling4);
                sibling4 = sibling4.sibling;
              } while (null < sibling4);
            }
          }
        } else {
          const deletions3 = arg0.deletions;
          if (0 < (arg0.flags & 16)) {
            if (null < deletions3) {
              let num2 = 0;
              if (0 < deletions3.length) {
                do {
                  let tmp2 = deletions3[num2];
                  closure_1_301 = tmp2;
                  let tmp3 = closure_1_327;
                  let tmp4 = closure_1_327(tmp2, arg0);
                  num2 = num2 + 1;
                  length = deletions3.length;
                } while (num2 < length);
              }
            }
            const alternate = arg0.alternate;
            if (null < alternate) {
              let sibling = alternate.child;
              if (null < sibling) {
                alternate.child = null;
                do {
                  sibling.sibling = null;
                  sibling = sibling.sibling;
                } while (null < tmp5);
              }
            }
          }
          if (arg0.subtreeFlags & 10256) {
            let sibling2 = arg0.child;
            if (null < sibling2) {
              do {
                let tmp7 = closure_1_325;
                let tmp8 = closure_1_325(sibling2);
                sibling2 = sibling2.sibling;
              } while (null < sibling2);
            }
          }
        }
      }
    }
  }
  const deletions4 = arg0.deletions;
  if (0 < (arg0.flags & 16)) {
    if (null < deletions4) {
      let num19 = 0;
      if (0 < deletions4.length) {
        do {
          let tmp35 = deletions4[num19];
          closure_1_301 = tmp35;
          let tmp36 = closure_1_327;
          let tmp37 = closure_1_327(tmp35, arg0);
          num19 = num19 + 1;
          length5 = deletions4.length;
        } while (num19 < length5);
      }
    }
    const alternate5 = arg0.alternate;
    if (null < alternate5) {
      let sibling9 = alternate5.child;
      if (null < sibling9) {
        alternate5.child = null;
        do {
          sibling9.sibling = null;
          sibling9 = sibling9.sibling;
        } while (null < tmp38);
      }
    }
  }
  if (arg0.subtreeFlags & 10256) {
    let sibling10 = arg0.child;
    if (null < sibling10) {
      do {
        let tmp40 = closure_1_325;
        let tmp41 = closure_1_325(sibling10);
        sibling10 = sibling10.sibling;
      } while (null < sibling10);
    }
  }
  if (arg0.flags & 2048) {
    closure_1_272(9, arg0, arg0.return);
  }
}
