package com.channapatna.namma.data

import com.channapatna.namma.data.entities.Artisan
import com.channapatna.namma.data.entities.EducationalContent
import com.channapatna.namma.data.entities.Toy
import com.channapatna.namma.data.entities.Workshop

object SampleData {
    private const val NOW = 1_768_400_000_000L

    val toys = listOf(
        Toy("123456", "Rocking Horse", "ರಾಕಿಂಗ್ ಹಾರ್ಸ್", "Animal Toy", "Traditional wooden rocking horse handcrafted with natural lac dyes.", "ನೈಸರ್ಗಿಕ ಲಾಕ್ ಬಣ್ಣಗಳಿಂದ ಕೈಯಿಂದ ಮಾಡಿದ ಸಾಂಪ್ರದಾಯಿಕ ರಾಕಿಂಗ್ ಹಾರ್ಸ್.", "", "mock://rocking_horse", "ART001", 1200.0, NOW, 45),
        Toy("234567", "Puzzle Elephant", "ಆನೆ ಒಗಟು", "Puzzle", "Colorful elephant puzzle with interlocking pieces.", "ಬಣ್ಣಬಣ್ಣದ ಆನೆ ಒಗಟು.", "", "mock://puzzle_elephant", "ART002", 800.0, NOW - 1000, 32),
        Toy("345678", "Spinning Top", "ಬುಗುರಿ", "Traditional Game", "Classic Channapatna spinning top with vibrant colors.", "ಚನ್ನಪಟ್ಟಣದ ಬಣ್ಣದ ಬುಗುರಿ.", "", "mock://spinning_top", "ART001", 350.0, NOW - 2000, 67),
        Toy("456789", "Toy Train Set", "ಆಟಿಕೆ ರೈಲು", "Vehicle", "Wooden train set with an engine and three carriages.", "ಎಂಜಿನ್ ಮತ್ತು ಮೂರು ಬೋಗಿಗಳ ಮರದ ರೈಲು.", "", "mock://train", "ART003", 1500.0, NOW - 3000, 28),
        Toy("567890", "Nesting Dolls", "ಗೂಡು ಗೊಂಬೆಗಳು", "Decorative", "Set of five nesting dolls with traditional designs.", "ಐದು ಸಾಂಪ್ರದಾಯಿಕ ಗೂಡು ಗೊಂಬೆಗಳ ಸೆಟ್.", "", "mock://nesting", "ART004", 950.0, NOW - 4000, 41),
        Toy("678901", "Animal Stacking Toy", "ಪ್ರಾಣಿ ಜೋಡಣೆ ಆಟಿಕೆ", "Educational", "Stacking animals that teach balance and sequence.", "ಸಮತೋಲನ ಕಲಿಸುವ ಪ್ರಾಣಿ ಜೋಡಣೆ ಆಟಿಕೆ.", "", "mock://stacking", "ART002", 650.0, NOW - 5000, 55),
        Toy("789012", "Wooden Car", "ಮರದ ಕಾರು", "Vehicle", "Smooth rolling car with an eco-friendly finish.", "ಪರಿಸರ ಸ್ನೇಹಿ ಮರದ ಕಾರು.", "", "mock://car", "ART005", 450.0, NOW - 6000, 73),
        Toy("890123", "Musical Rattle", "ಸಂಗೀತ ರಾಟಲ್", "Baby Toy", "Safe wooden rattle with a gentle sound for babies.", "ಮಕ್ಕಳಿಗೆ ಸುರಕ್ಷಿತ ಮರದ ರಾಟಲ್.", "", "mock://rattle", "ART003", 300.0, NOW - 7000, 89),
        Toy("901234", "Channapatna Doll", "ಚನ್ನಪಟ್ಟಣ ಗೊಂಬೆ", "Doll", "Traditional doll in vibrant attire.", "ಬಣ್ಣದ ಸಾಂಪ್ರದಾಯಿಕ ಗೊಂಬೆ.", "", "mock://doll", "ART001", 700.0, NOW - 8000, 36),
        Toy("012345", "Shape Sorter", "ಆಕಾರ ವಿಂಗಡಕ", "Educational", "Learning toy with shapes, colors, and smooth edges.", "ಆಕಾರ ಮತ್ತು ಬಣ್ಣ ಕಲಿಸುವ ಆಟಿಕೆ.", "", "mock://sorter", "ART004", 850.0, NOW - 9000, 52)
    )

    val artisans = listOf(
        Artisan("ART001", "Ravi Kumar", "ರವಿ ಕುಮಾರ್", "", "WS001", 25, "Rocking Horses, Traditional Toys", "Master craftsman with 25 years of Channapatna toy-making experience.", "25 ವರ್ಷಗಳ ಅನುಭವ ಹೊಂದಿರುವ ಮಾಸ್ಟರ್ ಕರಕುಶಲಿ."),
        Artisan("ART002", "Lakshmi Devi", "ಲಕ್ಷ್ಮೀ ದೇವಿ", "", "WS001", 18, "Puzzles, Educational Toys", "Award-winning artisan known for intricate educational toys.", "ಶೈಕ್ಷಣಿಕ ಆಟಿಕೆಗಳಿಗೆ ಹೆಸರುವಾಸಿಯಾದ ಪ್ರಶಸ್ತಿ ವಿಜೇತ ಕರಕುಶಲಿ."),
        Artisan("ART003", "Manjunath", "ಮಂಜುನಾಥ್", "", "WS002", 30, "Vehicles, Complex Sets", "Third-generation toy maker specializing in vehicle sets.", "ವಾಹನ ಸೆಟ್‌ಗಳಲ್ಲಿ ಪರಿಣತಿ ಹೊಂದಿದ ಮೂರನೇ ತಲೆಮಾರಿನ ಕರಕುಶಲಿ."),
        Artisan("ART004", "Suma Bai", "ಸುಮಾ ಬಾಯಿ", "", "WS003", 15, "Dolls, Decorative Items", "Creative artisan with a passion for dolls and decorative pieces.", "ಗೊಂಬೆಗಳು ಮತ್ತು ಅಲಂಕಾರಿಕ ವಸ್ತುಗಳ ಸೃಜನಶೀಲ ಕರಕುಶಲಿ."),
        Artisan("ART005", "Krishnappa", "ಕೃಷ್ಣಪ್ಪ", "", "WS002", 22, "Small Vehicles, Baby Toys", "Expert in safe, smooth toys for young children.", "ಮಕ್ಕಳಿಗೆ ಸುರಕ್ಷಿತ ಮತ್ತು ನಯವಾದ ಆಟಿಕೆಗಳ ಪರಿಣತಿ.")
    )

    val workshops = listOf(
        Workshop("WS001", "Heritage Toys Workshop", "ಹೆರಿಟೇಜ್ ಟಾಯ್ಸ್ ವರ್ಕ್‌ಶಾಪ್", "MG Road, Channapatna, Karnataka 571501", 12.6516, 77.2067, "+91 98765 43210", "Mon-Sat: 9 AM - 6 PM", "", "Rocking horses and educational toys"),
        Workshop("WS002", "Rainbow Crafts", "ರೇನ್‌ಬೋ ಕ್ರಾಫ್ಟ್ಸ್", "Temple Street, Channapatna, Karnataka 571501", 12.6520, 77.2080, "+91 98765 43211", "Mon-Sat: 8 AM - 7 PM", "", "Vehicles and baby toys"),
        Workshop("WS003", "Traditional Artisans Collective", "ಸಾಂಪ್ರದಾಯಿಕ ಕರಕುಶಲಿಗರ ಸಂಘ", "Gandhi Nagar, Channapatna, Karnataka 571501", 12.6530, 77.2050, "+91 98765 43212", "Mon-Fri: 9 AM - 5 PM", "", "Dolls and decorative toys"),
        Workshop("WS004", "Eco Toys Studio", "ಇಕೋ ಟಾಯ್ಸ್ ಸ್ಟುಡಿಯೋ", "Market Road, Channapatna, Karnataka 571501", 12.6545, 77.2090, "+91 98765 43213", "Tue-Sun: 10 AM - 6 PM", "", "Natural dye finishing"),
        Workshop("WS005", "Children's Delight Workshop", "ಮಕ್ಕಳ ಸಂತೋಷ ವರ್ಕ್‌ಶಾಪ್", "Station Road, Channapatna, Karnataka 571501", 12.6510, 77.2100, "+91 98765 43214", "Mon-Sat: 9 AM - 6 PM", "", "Baby-safe toys")
    )

    val education = listOf(
        EducationalContent(contentType = "HALE_WOOD", title = "Sourcing Hale Wood", titleKannada = "ಆಲದ ಮರವನ್ನು ಪಡೆಯುವುದು", description = "Wrightia tinctoria wood is selected for its soft texture and workability.", descriptionKannada = "ಆಲದ ಮರವನ್ನು ಅದರ ಮೃದು ವಿನ್ಯಾಸಕ್ಕಾಗಿ ಆಯ್ಕೆ ಮಾಡಲಾಗುತ್ತದೆ.", imageUri = "", videoUrl = "mock://sourcing", stepNumber = 1),
        EducationalContent(contentType = "HALE_WOOD", title = "Seasoning the Wood", titleKannada = "ಮರವನ್ನು ಒಣಗಿಸುವುದು", description = "The wood is dried to prevent cracking and warping.", descriptionKannada = "ಬಿರುಕು ತಪ್ಪಿಸಲು ಮರವನ್ನು ಒಣಗಿಸಲಾಗುತ್ತದೆ.", imageUri = "", videoUrl = "mock://seasoning", stepNumber = 2),
        EducationalContent(contentType = "HALE_WOOD", title = "Turning on the Lathe", titleKannada = "ಲೇಥ್‌ನಲ್ಲಿ ತಿರುಗಿಸುವುದು", description = "Blocks are spun on a lathe and shaped by hand tools.", descriptionKannada = "ಲೇಥ್‌ನಲ್ಲಿ ಮರಕ್ಕೆ ಆಕಾರ ನೀಡಲಾಗುತ್ತದೆ.", imageUri = "", videoUrl = "mock://lathe", stepNumber = 3),
        EducationalContent(contentType = "HALE_WOOD", title = "Smoothing & Finishing", titleKannada = "ಮೃದುವಾಗಿಸುವುದು", description = "The toy is polished until safe and smooth.", descriptionKannada = "ಆಟಿಕೆಯನ್ನು ನಯವಾಗಿ ಪಾಲಿಶ್ ಮಾಡಲಾಗುತ್ತದೆ.", imageUri = "", videoUrl = "mock://finish", stepNumber = 4),
        EducationalContent(contentType = "LAC_PROCESS", title = "Natural Lac Extraction", titleKannada = "ನೈಸರ್ಗಿಕ ಲಾಕ್", description = "Lac resin is harvested sustainably and prepared for color.", descriptionKannada = "ಲಾಕ್ ರಾಳವನ್ನು ಸುಸ್ಥಿರವಾಗಿ ಪಡೆಯಲಾಗುತ್ತದೆ.", imageUri = "", videoUrl = "mock://lac", stepNumber = 1),
        EducationalContent(contentType = "LAC_PROCESS", title = "Color Preparation", titleKannada = "ಬಣ್ಣ ತಯಾರಿ", description = "Natural pigments are blended into lac sticks.", descriptionKannada = "ನೈಸರ್ಗಿಕ ವರ್ಣಗಳನ್ನು ಲಾಕ್‌ನಲ್ಲಿ ಮಿಶ್ರಿಸಲಾಗುತ್ತದೆ.", imageUri = "", videoUrl = "mock://color", stepNumber = 2),
        EducationalContent(contentType = "LAC_PROCESS", title = "Applying Lac Dye", titleKannada = "ಲಾಕ್ ಬಣ್ಣ ಹಚ್ಚುವುದು", description = "Color is applied by friction while the toy rotates.", descriptionKannada = "ಆಟಿಕೆ ತಿರುಗುವಾಗ ಬಣ್ಣ ಹಚ್ಚಲಾಗುತ್ತದೆ.", imageUri = "", videoUrl = "mock://apply", stepNumber = 3),
        EducationalContent(contentType = "LAC_PROCESS", title = "Final Polish", titleKannada = "ಅಂತಿಮ ಪಾಲಿಶ್", description = "A leaf and soft cloth bring out the glossy finish.", descriptionKannada = "ಎಲೆ ಮತ್ತು ಬಟ್ಟೆಯಿಂದ ಹೊಳಪು ತರುತ್ತಾರೆ.", imageUri = "", videoUrl = "mock://polish", stepNumber = 4)
    )
}
