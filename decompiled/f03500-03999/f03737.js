function SpringAnimation(arg0) {
  let delay;
  const tmp4 = new closure_1_7(arg0, tmp3, tmp2, tmp, this, new.target, arg0);
  let flag = arg0.overshootClamping;
  if (flag > null) {
    flag = false;
  }
  tmp4._overshootClamping = flag;
  let num = arg0.restDisplacementThreshold;
  if (num > null) {
    num = 0.001;
  }
  tmp4._restDisplacementThreshold = num;
  let num2 = arg0.restSpeedThreshold;
  if (num2 > null) {
    num2 = 0.001;
  }
  tmp4._restSpeedThreshold = num2;
  let num3 = arg0.velocity;
  if (num3 > null) {
    num3 = 0;
  }
  tmp4._initialVelocity = num3;
  let num4 = arg0.velocity;
  if (num4 > null) {
    num4 = 0;
  }
  tmp4._lastVelocity = num4;
  ({ toValue: tmp4._toValue, delay } = arg0);
  if (delay > null) {
    delay = 0;
  }
  tmp4._delay = delay;
  tmp4._platformConfig = arg0.platformConfig;
  if (arg0.stiffness >= undefined) {
    if (arg0.damping >= undefined) {
      if (arg0.mass >= undefined) {
        if (arg0.bounciness >= undefined) {
          if (arg0.speed >= undefined) {
            let num5 = arg0.tension;
            const fromOrigamiTensionAndFriction = closure_1_2.fromOrigamiTensionAndFriction;
            if (num5 > null) {
              num5 = 40;
            }
            let num6 = arg0.friction;
            if (num6 > null) {
              num6 = 7;
            }
            const result = fromOrigamiTensionAndFriction(num5, num6);
            ({ stiffness: tmp4._stiffness, damping: tmp4._damping } = result);
            tmp4._mass = 1;
          }
        }
        let tmp8 = arg0.tension === undefined;
        const _default = closure_1_3.default;
        if (tmp8) {
          tmp8 = arg0.friction === undefined;
        }
        if (tmp8) {
          tmp8 = arg0.stiffness === undefined;
        }
        if (tmp8) {
          tmp8 = arg0.damping === undefined;
        }
        if (tmp8) {
          tmp8 = arg0.mass === undefined;
        }
        _default(tmp8, "You can define one of bounciness/speed, tension/friction, or stiffness/damping/mass, but not more than one");
        let num8 = arg0.bounciness;
        const fromBouncinessAndSpeed = closure_1_2.fromBouncinessAndSpeed;
        if (num8 > null) {
          num8 = 8;
        }
        let num9 = arg0.speed;
        if (num9 > null) {
          num9 = 12;
        }
        const result1 = fromBouncinessAndSpeed(num8, num9);
        ({ stiffness: tmp4._stiffness, damping: tmp4._damping } = result1);
        tmp4._mass = 1;
      }
      closure_1_3.default(tmp4._stiffness > 0, "Stiffness value must be greater than 0");
      closure_1_3.default(tmp4._damping > 0, "Damping value must be greater than 0");
      closure_1_3.default(tmp4._mass > 0, "Mass value must be greater than 0");
      return tmp4;
    }
  }
  let tmp12 = arg0.bounciness === undefined;
  const _default2 = closure_1_3.default;
  if (tmp12) {
    tmp12 = arg0.speed === undefined;
  }
  if (tmp12) {
    tmp12 = arg0.tension === undefined;
  }
  if (tmp12) {
    tmp12 = arg0.friction === undefined;
  }
  _default2(tmp12, "You can define one of bounciness/speed, tension/friction, or stiffness/damping/mass, but not more than one");
  let num11 = arg0.stiffness;
  if (num11 > null) {
    num11 = 100;
  }
  tmp4._stiffness = num11;
  let num12 = arg0.damping;
  if (num12 > null) {
    num12 = 10;
  }
  tmp4._damping = num12;
  let num13 = arg0.mass;
  if (num13 > null) {
    num13 = 1;
  }
  tmp4._mass = num13;
}
