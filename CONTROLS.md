# Driver controls

One gamepad, Driver Station port 0. A Logitech pad needs to be in X mode. That is the stick layout this code reads.

Push a stick to drive. Press the stick straight down to change speed. Holding a press does not keep stepping.

## Driving

Tank drive. The left stick drives the left wheels. The right stick drives the right wheels.

| Control | What it does |
| --- | --- |
| Left stick forward | Left side forward |
| Left stick back | Left side back |
| Right stick forward | Right side forward |
| Right stick back | Right side back |
| Both sticks forward | Drive straight |
| Both sticks back to center | Stop. The motors brake. |

Stick travel inside 5% is stopped. Past that, the throw is squared, so small movements stay fine and a full push still reaches the current speed cap.

The sticks also drive if the robot is enabled in autonomous. There is no auto routine.

## Speed

The robot enables at 30% speed. Each click moves one step. The slow end is 30%. The fast end is full.

| Control | What it does |
| --- | --- |
| Press the left stick | Slow down 10%. Stops at 30%. |
| Press the right stick | Speed up 10%. Stops at full. |

| Cap | Volts at a full stick |
| --- | --- |
| 30% | 3.6 |
| 40% | 4.8 |
| 50% | 6.0 |
| 60% | 7.2 |
| 70% | 8.4 |
| 80% | 9.6 |
| 90% | 10.8 |
| 100% | 12.0 |

That cap is a percent of 12 volts, so the same stick holds its speed as the battery sags, until the pack cannot supply the request. Shuffleboard shows the cap as `Drive/Speed limit percent`.

## Not on this controller yet

The t-shirt cannon has no button yet.
