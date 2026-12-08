package com.example.data

import com.example.model.AppNotification
import com.example.model.HomeService
import com.example.model.NotificationType
import com.example.model.RequestStatus
import com.example.model.ServiceCategory
import com.example.model.ServiceRequest
import com.example.model.SpecialOffer
import com.example.model.UserProfile

object SampleData {
  val defaultProfile =
    UserProfile(
      name = "Alex Morgan",
      email = "alex.morgan@fastservice.demo",
      phone = "+1 (555) 234-8910",
      address = "742 Evergreen Terrace, Apt 4B, Austin, TX",
    )

  val services: List<HomeService> =
    listOf(
      HomeService(
        id = "srv_plumb_leak",
        title = "Pipe Leak & Tap Repair",
        category = ServiceCategory.PLUMBER,
        shortDescription = "Fix dripping faucets, burst joints, and under-sink pipe leaks fast.",
        detailedDescription =
          "Our certified plumbing specialists diagnose and seal leaking pipes, replace worn-out washers or cartridges, and pressure-test joints to stop water waste and prevent moisture damage.",
        startingPrice = 39,
        visitCharge = 15,
        rating = 4.9,
        reviewCount = 342,
        estimatedDuration = "45–60 mins",
        features =
          listOf(
            "Full pressure & moisture check around affected fixtures",
            "High-grade sealants and replacement gaskets included",
            "30-day workmanship warranty on all repairs",
            "Clean workspace guarantee after completion",
          ),
        isPopular = true,
      ),
      HomeService(
        id = "srv_plumb_drain",
        title = "Drain & Sink Unclogging",
        category = ServiceCategory.PLUMBER,
        shortDescription = "Clear stubborn kitchen, bathroom, or floor drain blockages safely.",
        detailedDescription =
          "Deep mechanical snaking and eco-safe line flushing to clear grease, hair, and mineral buildup without harming residential PVC or copper piping.",
        startingPrice = 49,
        visitCharge = 15,
        rating = 4.8,
        reviewCount = 215,
        estimatedDuration = "60 mins",
        features =
          listOf(
            "Motorized drain auger clearing up to 25 ft",
            "Trap disassembly, cleaning, and re-sealing",
            "Odor-neutralizing pipe flush included",
            "Upfront quote before any major part replacement",
          ),
        isPopular = false,
      ),
      HomeService(
        id = "srv_elec_wiring",
        title = "Switch, Socket & Breaker Fix",
        category = ServiceCategory.ELECTRICIAN,
        shortDescription = "Troubleshoot tripping breakers, dead outlets, and loose switches.",
        detailedDescription =
          "Licensed electricians inspect faulty circuits, replace burnt sockets or switches, tighten panel terminals, and verify proper earthing and load safety.",
        startingPrice = 35,
        visitCharge = 15,
        rating = 4.9,
        reviewCount = 418,
        estimatedDuration = "45 mins",
        features =
          listOf(
            "Digital voltage, polarity, and earthing diagnostics",
            "Safe isolation and replacement of faulty switches/outlets",
            "Circuit load check to prevent recurring trips",
            "90-day service assurance",
          ),
        isPopular = true,
      ),
      HomeService(
        id = "srv_elec_fan",
        title = "Ceiling Fan & Light Installation",
        category = ServiceCategory.ELECTRICIAN,
        shortDescription = "Precision mounting and wiring for ceiling fans, chandeliers, and LEDs.",
        detailedDescription =
          "Complete fixture assembly, bracket anchoring, balanced blade alignment, and wall regulator or smart dimmer hookup.",
        startingPrice = 45,
        visitCharge = 15,
        rating = 4.8,
        reviewCount = 189,
        estimatedDuration = "50–75 mins",
        features =
          listOf(
            "Heavy-duty ceiling anchor & vibration-free balancing",
            "Regulator or dimmer switch pairing",
            "Safe removal of existing old fixture",
            "Post-install airflow & noise verification",
          ),
        isPopular = false,
      ),
      HomeService(
        id = "srv_ac_tuneup",
        title = "AC Deep Clean & Gas Tune-Up",
        category = ServiceCategory.AC_REPAIR,
        shortDescription = "Boost cooling power with coil jet-wash, filter sanitization, and gas check.",
        detailedDescription =
          "Restore peak cooling efficiency and lower energy bills. Includes indoor evaporator coil pressure wash, drain line flushing, outdoor condenser cleaning, and refrigerant pressure verification.",
        startingPrice = 59,
        visitCharge = 19,
        rating = 4.9,
        reviewCount = 526,
        estimatedDuration = "60–90 mins",
        features =
          listOf(
            "Waterproof jacket spray wash for indoor coils & blower",
            "Drain pipe vacuum flush to prevent indoor leaks",
            "Refrigerant PSI & thermostat accuracy inspection",
            "Anti-bacterial filter & fin sanitization",
          ),
        isPopular = true,
      ),
      HomeService(
        id = "srv_ac_repair",
        title = "AC Cooling & Compressor Repair",
        category = ServiceCategory.AC_REPAIR,
        shortDescription = "Fix warm air, loud compressor noise, or sudden AC shutdowns.",
        detailedDescription =
          "Expert HVAC diagnostics for split and window AC units covering capacitor replacement, PCB inspection, sensor calibration, and leak detection.",
        startingPrice = 55,
        visitCharge = 19,
        rating = 4.7,
        reviewCount = 164,
        estimatedDuration = "60–90 mins",
        features =
          listOf(
            "Full PCB, capacitor, and compressor amp draw testing",
            "Nitrogen pressure test for refrigerant leaks",
            "Genuine OEM spare parts with warranty",
            "Temperature drop verification before handoff",
          ),
        isPopular = false,
      ),
      HomeService(
        id = "srv_carp_door",
        title = "Door Lock, Hinge & Alignment Fix",
        category = ServiceCategory.CARPENTER,
        shortDescription = "Fix jamming wooden doors, loose hinges, and smart/deadbolt lock installs.",
        detailedDescription =
          "Skilled finish carpenters plane swollen door edges, reinforce stripped hinge screws, and install deadbolts or smart locks cleanly.",
        startingPrice = 42,
        visitCharge = 15,
        rating = 4.8,
        reviewCount = 204,
        estimatedDuration = "45–60 mins",
        features =
          listOf(
            "Precision planing and latch strike-plate alignment",
            "Heavy-duty hinge reinforcement & lubrication",
            "Deadbolt, mortise, or smart lock fitting",
            "Dust-sheet protection during woodwork",
          ),
        isPopular = true,
      ),
      HomeService(
        id = "srv_carp_furniture",
        title = "Modular Furniture Assembly & Repair",
        category = ServiceCategory.CARPENTER,
        shortDescription = "Assemble wardrobes, beds, desks, or fix wobbly cabinets and drawers.",
        detailedDescription =
          "Fast, level assembly of flat-pack furniture or structural repair of drawer runners, soft-close hinges, and cabinet shelves.",
        startingPrice = 48,
        visitCharge = 15,
        rating = 4.8,
        reviewCount = 143,
        estimatedDuration = "60–90 mins",
        features =
          listOf(
            "Laser-level alignment and wall-anchor safety",
            "Drawer channel & soft-close hinge adjustment",
            "All fastening hardware checked for rigidity",
            "Packaging tidy-up before departure",
          ),
        isPopular = false,
      ),
      HomeService(
        id = "srv_paint_room",
        title = "Interior Wall Touch-Up & Painting",
        category = ServiceCategory.PAINTER,
        shortDescription = "Smooth patch-ups, accent walls, or full room repainting with low-VOC paint.",
        detailedDescription =
          "From scuff & crack putty repair to crisp two-coat roller finishes. Includes furniture masking, floor drop cloths, and spotless edge cutting.",
        startingPrice = 89,
        visitCharge = 20,
        rating = 4.9,
        reviewCount = 178,
        estimatedDuration = "3–5 hours",
        features =
          listOf(
            "Full floor & furniture masking protection",
            "Wall crack sanding, putty leveling & primer coat",
            "Washable matte or satin low-odor finish",
            "Zero paint-splatter post-job cleanup",
          ),
        isPopular = false,
      ),
      HomeService(
        id = "srv_appl_washer",
        title = "Washer & Refrigerator Repair",
        category = ServiceCategory.APPLIANCE_REPAIR,
        shortDescription = "Resolve drainage errors, spin vibration, or fridge cooling issues.",
        detailedDescription =
          "Factory-trained appliance technicians service front-load washers, dryers, and double-door refrigerators with diagnostic meters and genuine parts.",
        startingPrice = 49,
        visitCharge = 15,
        rating = 4.8,
        reviewCount = 267,
        estimatedDuration = "60 mins",
        features =
          listOf(
            "Error code diagnostics & drain pump/thermostat check",
            "Door gasket & compressor relay inspection",
            "Upfront transparent spare-part estimate",
            "45-day repair guarantee",
          ),
        isPopular = true,
      ),
      HomeService(
        id = "srv_clean_home",
        title = "Deep Kitchen & Bathroom Sanitization",
        category = ServiceCategory.CLEANING,
        shortDescription = "Intensive degreasing, descaling, and steam sanitization for spotless rooms.",
        detailedDescription =
          "Two-person cleaning crew equipped with steam sanitizers and non-toxic degreasers for tiles, grout, stove hoods, fixtures, and glass.",
        startingPrice = 69,
        visitCharge = 0,
        rating = 4.9,
        reviewCount = 391,
        estimatedDuration = "2–3 hours",
        features =
          listOf(
            "High-temp steam sanitization of tiles & grout",
            "Chimney hood, stove & cabinet exterior degreasing",
            "Hard-water scale removal on glass & chrome",
            "100% pet- and kid-safe eco cleaning agents",
          ),
        isPopular = false,
      ),
    )

  val specialOffers: List<SpecialOffer> =
    listOf(
      SpecialOffer(
        id = "offer_ac20",
        badge = "20% OFF",
        title = "Summer AC Tune-Up",
        subtitle = "Jet-wash coil clean + cooling check",
        promoCode = "FASTAC20",
        targetServiceId = "srv_ac_tuneup",
      ),
      SpecialOffer(
        id = "offer_plumb15",
        badge = "SAVE $15",
        title = "Zero Visit Fee Plumbing",
        subtitle = "On any pipe leak or drain booking today",
        promoCode = "LEAKFREE",
        targetServiceId = "srv_plumb_leak",
      ),
      SpecialOffer(
        id = "offer_clean10",
        badge = "15% OFF",
        title = "Sparkling Kitchen Bundle",
        subtitle = "Deep degreasing & steam sanitization",
        promoCode = "SPARK15",
        targetServiceId = "srv_clean_home",
      ),
    )

  val initialRequests: List<ServiceRequest> =
    listOf(
      ServiceRequest(
        id = "FS-8492",
        serviceId = "srv_ac_tuneup",
        serviceName = "AC Deep Clean & Gas Tune-Up",
        category = ServiceCategory.AC_REPAIR,
        problemDescription = "Master bedroom split AC airflow feels weak and makes a light humming noise.",
        customerName = defaultProfile.name,
        phoneNumber = defaultProfile.phone,
        address = defaultProfile.address,
        preferredDate = "Dec 07, 2026",
        preferredTime = "02:00 PM",
        estimatedPrice = 59,
        status = RequestStatus.IN_PROGRESS,
        technicianName = "Marcus Vance",
        technicianPhone = "+1 (555) 890-4412",
        technicianRating = 4.9,
        createdAtLabel = "Today, 10:15 AM",
      ),
      ServiceRequest(
        id = "FS-8475",
        serviceId = "srv_elec_wiring",
        serviceName = "Switch, Socket & Breaker Fix",
        category = ServiceCategory.ELECTRICIAN,
        problemDescription = "Kitchen GFCI outlet stopped working after running the toaster and kettle together.",
        customerName = defaultProfile.name,
        phoneNumber = defaultProfile.phone,
        address = defaultProfile.address,
        preferredDate = "Dec 08, 2026",
        preferredTime = "11:30 AM",
        estimatedPrice = 35,
        status = RequestStatus.ASSIGNED,
        technicianName = "Elena Rostova",
        technicianPhone = "+1 (555) 612-3398",
        technicianRating = 4.9,
        createdAtLabel = "Yesterday",
      ),
      ServiceRequest(
        id = "FS-8460",
        serviceId = "srv_plumb_leak",
        serviceName = "Pipe Leak & Tap Repair",
        category = ServiceCategory.PLUMBER,
        problemDescription = "Slow drip under the guest bathroom vanity P-trap when the faucet runs.",
        customerName = defaultProfile.name,
        phoneNumber = defaultProfile.phone,
        address = defaultProfile.address,
        preferredDate = "Dec 09, 2026",
        preferredTime = "09:00 AM",
        estimatedPrice = 39,
        status = RequestStatus.PENDING,
        technicianName = null,
        technicianPhone = null,
        technicianRating = null,
        createdAtLabel = "Dec 05, 2026",
      ),
      ServiceRequest(
        id = "FS-8411",
        serviceId = "srv_carp_door",
        serviceName = "Door Lock, Hinge & Alignment Fix",
        category = ServiceCategory.CARPENTER,
        problemDescription = "Front patio wooden door rubs against the upper frame and deadbolt sticks.",
        customerName = defaultProfile.name,
        phoneNumber = defaultProfile.phone,
        address = defaultProfile.address,
        preferredDate = "Dec 01, 2026",
        preferredTime = "04:30 PM",
        estimatedPrice = 42,
        status = RequestStatus.COMPLETED,
        technicianName = "Daniel Brooks",
        technicianPhone = "+1 (555) 703-1129",
        technicianRating = 4.8,
        createdAtLabel = "Dec 01, 2026",
      ),
      ServiceRequest(
        id = "FS-8389",
        serviceId = "srv_paint_room",
        serviceName = "Interior Wall Touch-Up & Painting",
        category = ServiceCategory.PAINTER,
        problemDescription = "Hallway accent wall repainting request (rescheduled by customer).",
        customerName = defaultProfile.name,
        phoneNumber = defaultProfile.phone,
        address = defaultProfile.address,
        preferredDate = "Nov 28, 2026",
        preferredTime = "10:00 AM",
        estimatedPrice = 89,
        status = RequestStatus.CANCELLED,
        technicianName = null,
        technicianPhone = null,
        technicianRating = null,
        createdAtLabel = "Nov 27, 2026",
      ),
    )

  val initialNotifications: List<AppNotification> =
    listOf(
      AppNotification(
        id = "notif_1",
        title = "Technician In Progress",
        message = "Marcus Vance has arrived and started work on your AC Deep Clean & Gas Tune-Up (FS-8492).",
        timestamp = "12 mins ago",
        type = NotificationType.STATUS_UPDATED,
        isRead = false,
        relatedRequestId = "FS-8492",
      ),
      AppNotification(
        id = "notif_2",
        title = "Technician Assigned",
        message = "Elena Rostova (4.9★) is assigned to booking FS-8475 for Dec 08 at 11:30 AM.",
        timestamp = "2 hours ago",
        type = NotificationType.TECHNICIAN_ASSIGNED,
        isRead = false,
        relatedRequestId = "FS-8475",
      ),
      AppNotification(
        id = "notif_3",
        title = "Request Submitted",
        message = "Your Pipe Leak & Tap Repair request (FS-8460) has been received. We are matching a nearby pro.",
        timestamp = "Yesterday",
        type = NotificationType.REQUEST_SUBMITTED,
        isRead = true,
        relatedRequestId = "FS-8460",
      ),
      AppNotification(
        id = "notif_4",
        title = "20% Off Summer AC Tune-Up",
        message = "Use promo code FASTAC20 on your next AC inspection and coil cleaning booking.",
        timestamp = "2 days ago",
        type = NotificationType.PROMO_OFFER,
        isRead = true,
        relatedServiceId = "srv_ac_tuneup",
      ),
    )
}
